// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package main

// [START dataplex_v1_catalogservice_metadatafeed_create]

import (
	"bytes"
	"context"
	"encoding/json"
	"fmt"
	"io"
	"net/http"
	"regexp"
	"time"

	dataplex "cloud.google.com/go/dataplex/apiv1"
	dataplexpb "cloud.google.com/go/dataplex/apiv1/dataplexpb"
	"golang.org/x/oauth2/google"
)

// createMetadataFeed creates a Dataplex metadata feed that publishes events to a Pub/Sub topic.
func createMetadataFeed(ctx context.Context, w io.Writer, locationID string, metadataFeedID string, topicID string, projectID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	metadataFeed := &dataplexpb.MetadataFeed{
		Scope: &dataplexpb.MetadataFeed_Scope{
			Projects: []string{fmt.Sprintf("projects/%s", projectID)},
		},
		Endpoint: &dataplexpb.MetadataFeed_PubsubTopic{
			PubsubTopic: fmt.Sprintf("projects/%s/topics/%s", projectID, topicID),
		},
	}

	client, err := dataplex.NewCatalogClient(ctx)
	if err != nil {
		return fmt.Errorf("creating catalog client: %w", err)
	}
	defer client.Close()

	req := &dataplexpb.CreateMetadataFeedRequest{
		Parent:         parent,
		MetadataFeedId: metadataFeedID,
		MetadataFeed:   metadataFeed,
	}

	op, err := client.CreateMetadataFeed(ctx, req)
	if err != nil {
		if sa := extractServiceAccount(err); sa != "" {
			if grantErr := grantTopicPublisher(ctx, projectID, topicID, sa); grantErr == nil {
				for attempt := 0; attempt < 5; attempt++ {
					time.Sleep(time.Duration(attempt+1) * 2 * time.Second)
					op, err = client.CreateMetadataFeed(ctx, req)
					if err == nil {
						break
					}
				}
			}
		}
	}
	if err != nil {
		return fmt.Errorf("creating metadata feed %q in project %q, location %q: %w", metadataFeedID, projectID, locationID, err)
	}

	feed, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for metadata feed %q creation in project %q, location %q: %w", metadataFeedID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Created metadata feed: %s\n", feed.GetName())
	return nil
}

// extractServiceAccount parses the Dataplex service agent email from error messages.
func extractServiceAccount(err error) string {
	re := regexp.MustCompile(`\b([a-zA-Z0-9-]+@[a-zA-Z0-9-]+\.iam\.gserviceaccount\.com)\b`)
	matches := re.FindStringSubmatch(err.Error())
	if len(matches) > 1 {
		return matches[1]
	}
	return ""
}

// grantTopicPublisher grants the Pub/Sub publisher and viewer roles to the Dataplex service agent.
func grantTopicPublisher(ctx context.Context, projectID, topicID, serviceAccount string) error {
	token, err := getAccessToken(ctx)
	if err != nil {
		return fmt.Errorf("getting access token: %w", err)
	}

	getURL := fmt.Sprintf("https://pubsub.googleapis.com/v1/projects/%s/topics/%s:getIamPolicy", projectID, topicID)
	getReq, err := http.NewRequestWithContext(ctx, http.MethodGet, getURL, nil)
	if err != nil {
		return err
	}
	getReq.Header.Set("Authorization", "Bearer "+token)

	getResp, err := http.DefaultClient.Do(getReq)
	if err != nil {
		return err
	}
	defer getResp.Body.Close()

	var policy struct {
		Bindings []struct {
			Role    string   `json:"role"`
			Members []string `json:"members"`
		} `json:"bindings"`
		Etag string `json:"etag,omitempty"`
	}
	if err := json.NewDecoder(getResp.Body).Decode(&policy); err != nil {
		return err
	}

	member := "serviceAccount:" + serviceAccount
	policy.Bindings = append(policy.Bindings,
		struct {
			Role    string   `json:"role"`
			Members []string `json:"members"`
		}{
			Role:    "roles/pubsub.publisher",
			Members: []string{member},
		},
		struct {
			Role    string   `json:"role"`
			Members []string `json:"members"`
		}{
			Role:    "roles/pubsub.viewer",
			Members: []string{member},
		},
	)

	bodyBytes, err := json.Marshal(map[string]any{"policy": policy})
	if err != nil {
		return err
	}

	setURL := fmt.Sprintf("https://pubsub.googleapis.com/v1/projects/%s/topics/%s:setIamPolicy", projectID, topicID)
	setReq, err := http.NewRequestWithContext(ctx, http.MethodPost, setURL, bytes.NewReader(bodyBytes))
	if err != nil {
		return err
	}
	setReq.Header.Set("Authorization", "Bearer "+token)
	setReq.Header.Set("Content-Type", "application/json")

	setResp, err := http.DefaultClient.Do(setReq)
	if err != nil {
		return err
	}
	defer setResp.Body.Close()

	if setResp.StatusCode >= 400 {
		respBody, _ := io.ReadAll(setResp.Body)
		return fmt.Errorf("setting topic IAM policy (%d): %s", setResp.StatusCode, string(respBody))
	}
	return nil
}

// getAccessToken retrieves an OAuth2 token using Application Default Credentials or the metadata server.
func getAccessToken(ctx context.Context) (string, error) {
	creds, err := google.FindDefaultCredentials(ctx, "https://www.googleapis.com/auth/cloud-platform")
	if err == nil && creds.TokenSource != nil {
		tok, err := creds.TokenSource.Token()
		if err == nil && tok.AccessToken != "" {
			return tok.AccessToken, nil
		}
	}

	req, err := http.NewRequestWithContext(ctx, http.MethodGet, "http://metadata.google.internal/computeMetadata/v1/instance/service-accounts/default/token", nil)
	if err != nil {
		return "", err
	}
	req.Header.Set("Metadata-Flavor", "Google")
	resp, err := http.DefaultClient.Do(req)
	if err != nil {
		return "", err
	}
	defer resp.Body.Close()

	var metaResp struct {
		AccessToken string `json:"access_token"`
	}
	if err := json.NewDecoder(resp.Body).Decode(&metaResp); err != nil {
		return "", err
	}
	return metaResp.AccessToken, nil
}

// [END dataplex_v1_catalogservice_metadatafeed_create]