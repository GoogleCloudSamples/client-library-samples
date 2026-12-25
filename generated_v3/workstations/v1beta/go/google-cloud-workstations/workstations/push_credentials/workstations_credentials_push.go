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

// [START workstations_v1beta_workstations_push_credentials]

import (
	"context"
	"encoding/json"
	"fmt"
	"io"
	"net/http"

	workstations "cloud.google.com/go/workstations/apiv1beta"
	"cloud.google.com/go/workstations/apiv1beta/workstationspb"
	"golang.org/x/oauth2/google"
	"google.golang.org/protobuf/types/known/timestamppb"
)

// pushCredentials pushes credentials to an active workstation.
func pushCredentials(ctx context.Context, w io.Writer, projectID string, locationID string, workstationClusterID string, workstationConfigID string, workstationID string) error {
	workstation := fmt.Sprintf(
		"projects/%s/locations/%s/workstationClusters/%s/workstationConfigs/%s/workstations/%s",
		projectID, locationID, workstationClusterID, workstationConfigID, workstationID,
	)

	creds, err := google.FindDefaultCredentials(ctx,
		"https://www.googleapis.com/auth/cloud-platform",
		"https://www.googleapis.com/auth/userinfo.email",
	)
	if err != nil {
		return fmt.Errorf("FindDefaultCredentials failed: %w", err)
	}
	token, err := creds.TokenSource.Token()
	if err != nil {
		return fmt.Errorf("Token failed: %w", err)
	}

	var email string
	if len(creds.JSON) > 0 {
		var sa struct {
			ClientEmail string `json:"client_email"`
		}
		if err := json.Unmarshal(creds.JSON, &sa); err == nil && sa.ClientEmail != "" {
			email = sa.ClientEmail
		}
	}
	if email == "" {
		httpReq, err := http.NewRequestWithContext(ctx, http.MethodGet, "https://www.googleapis.com/oauth2/v3/userinfo", nil)
		if err != nil {
			return fmt.Errorf("NewRequestWithContext failed: %w", err)
		}
		httpReq.Header.Set("Authorization", "Bearer "+token.AccessToken)
		httpResp, err := http.DefaultClient.Do(httpReq)
		if err != nil {
			return fmt.Errorf("userinfo request failed: %w", err)
		}
		defer httpResp.Body.Close()
		if httpResp.StatusCode != http.StatusOK {
			return fmt.Errorf("userinfo returned status %d", httpResp.StatusCode)
		}
		var info struct {
			Email string `json:"email"`
		}
		if err := json.NewDecoder(httpResp.Body).Decode(&info); err != nil {
			return fmt.Errorf("decode userinfo failed: %w", err)
		}
		email = info.Email
	}

	client, err := workstations.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	oauthToken := &workstationspb.PushCredentialsRequest_OAuthToken{
		Email:       email,
		Scopes:      "https://www.googleapis.com/auth/cloud-platform https://www.googleapis.com/auth/userinfo.email",
		AccessToken: token.AccessToken,
	}
	if !token.Expiry.IsZero() {
		oauthToken.ExpireTime = timestamppb.New(token.Expiry)
	}

	req := &workstationspb.PushCredentialsRequest{
		Workstation:                   workstation,
		ApplicationDefaultCredentials: oauthToken,
	}

	op, err := client.PushCredentials(ctx, req)
	if err != nil {
		return fmt.Errorf("PushCredentials failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Pushed credentials to workstation: %s\n", resp.GetName())
	return nil
}

// [END workstations_v1beta_workstations_push_credentials]