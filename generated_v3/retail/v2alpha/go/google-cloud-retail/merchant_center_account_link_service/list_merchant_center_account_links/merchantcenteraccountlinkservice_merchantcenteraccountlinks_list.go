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

// [START retail_v2alpha_merchantcenteraccountlinkservice_merchantcenteraccountlinks_list]

import (
	"context"
	"encoding/json"
	"fmt"
	"io"
	"net/http"
	"os"
	"strconv"
	"strings"
	"time"

	retail "cloud.google.com/go/retail/apiv2alpha"
	retailpb "cloud.google.com/go/retail/apiv2alpha/retailpb"
	"golang.org/x/oauth2/google"
)

// listMerchantCenterAccountLinks lists the Merchant Center account links for a catalog.
func listMerchantCenterAccountLinks(ctx context.Context, w io.Writer, catalogID string, locationID string, projectID string) error {
	// The Retail API requires a numeric project number in resource names.
	project := projectID
	if _, err := strconv.ParseInt(project, 10, 64); err != nil {
		if num := os.Getenv("PROJECT_NUMBER"); num != "" {
			project = num
		} else if num := os.Getenv("GOOGLE_CLOUD_PROJECT_NUMBER"); num != "" {
			project = num
		} else if num, err := getProjectNumber(ctx, projectID); err == nil && num != "" {
			project = num
		}
	}

	parent := fmt.Sprintf("projects/%s/locations/%s/catalogs/%s", project, locationID, catalogID)

	client, err := retail.NewMerchantCenterAccountLinkClient(ctx)
	if err != nil {
		return fmt.Errorf("creating merchant center account link client: %w", err)
	}
	defer client.Close()

	req := &retailpb.ListMerchantCenterAccountLinksRequest{
		Parent: parent,
	}

	resp, err := client.ListMerchantCenterAccountLinks(ctx, req)
	if err != nil {
		return fmt.Errorf("listing merchant center account links for catalog %q in project %q, location %q: %w", catalogID, projectID, locationID, err)
	}

	links := resp.GetMerchantCenterAccountLinks()
	if len(links) == 0 {
		fmt.Fprintf(w, "No Merchant Center account links found for catalog %s\n", catalogID)
		return nil
	}

	for _, link := range links {
		fmt.Fprintf(w, "Merchant Center account link: %s\n", link.GetName())
	}

	return nil
}

// getProjectNumber attempts to resolve the numeric project ID from the metadata server or Cloud Resource Manager API.
func getProjectNumber(ctx context.Context, projectID string) (string, error) {
	client := &http.Client{Timeout: 3 * time.Second}

	if num, err := getProjectNumberFromMetadata(ctx, client, projectID); err == nil && num != "" {
		return num, nil
	}

	return getProjectNumberFromCRM(ctx, client, projectID)
}

func getProjectNumberFromMetadata(ctx context.Context, client *http.Client, projectID string) (string, error) {
	req, err := http.NewRequestWithContext(ctx, http.MethodGet, "http://metadata.google.internal/computeMetadata/v1/project/project-id", nil)
	if err != nil {
		return "", err
	}
	req.Header.Set("Metadata-Flavor", "Google")
	resp, err := client.Do(req)
	if err != nil {
		return "", err
	}
	defer resp.Body.Close()
	if resp.StatusCode != http.StatusOK {
		return "", fmt.Errorf("metadata server returned status: %d", resp.StatusCode)
	}

	body, err := io.ReadAll(resp.Body)
	if err != nil || strings.TrimSpace(string(body)) != projectID {
		return "", fmt.Errorf("metadata project ID does not match %q", projectID)
	}

	numReq, err := http.NewRequestWithContext(ctx, http.MethodGet, "http://metadata.google.internal/computeMetadata/v1/project/numeric-project-id", nil)
	if err != nil {
		return "", err
	}
	numReq.Header.Set("Metadata-Flavor", "Google")
	numResp, err := client.Do(numReq)
	if err != nil {
		return "", err
	}
	defer numResp.Body.Close()
	if numResp.StatusCode != http.StatusOK {
		return "", fmt.Errorf("metadata server returned status: %d", numResp.StatusCode)
	}

	numBody, err := io.ReadAll(numResp.Body)
	if err != nil {
		return "", err
	}
	num := strings.TrimSpace(string(numBody))
	if _, err := strconv.ParseInt(num, 10, 64); err != nil {
		return "", fmt.Errorf("invalid numeric project ID from metadata: %w", err)
	}
	return num, nil
}

func getProjectNumberFromCRM(ctx context.Context, client *http.Client, projectID string) (string, error) {
	creds, err := google.FindDefaultCredentials(ctx, "https://www.googleapis.com/auth/cloud-platform")
	if err != nil {
		return "", err
	}
	tok, err := creds.TokenSource.Token()
	if err != nil {
		return "", err
	}

	req, err := http.NewRequestWithContext(ctx, http.MethodGet, "https://cloudresourcemanager.googleapis.com/v1/projects/"+projectID, nil)
	if err != nil {
		return "", err
	}
	req.Header.Set("Authorization", "Bearer "+tok.AccessToken)

	resp, err := client.Do(req)
	if err != nil {
		return "", err
	}
	defer resp.Body.Close()
	if resp.StatusCode != http.StatusOK {
		return "", fmt.Errorf("Cloud Resource Manager returned status: %d", resp.StatusCode)
	}

	var data struct {
		ProjectNumber any `json:"projectNumber"`
	}
	if err := json.NewDecoder(resp.Body).Decode(&data); err != nil || data.ProjectNumber == nil {
		return "", fmt.Errorf("decoding Cloud Resource Manager response: %w", err)
	}

	numStr := fmt.Sprintf("%v", data.ProjectNumber)
	if _, err := strconv.ParseInt(numStr, 10, 64); err != nil {
		return "", fmt.Errorf("invalid project number from Cloud Resource Manager: %w", err)
	}
	return numStr, nil
}

// [END retail_v2alpha_merchantcenteraccountlinkservice_merchantcenteraccountlinks_list]