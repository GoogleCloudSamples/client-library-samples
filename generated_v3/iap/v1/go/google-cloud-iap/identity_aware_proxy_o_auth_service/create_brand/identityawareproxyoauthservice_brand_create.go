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

// [START iap_v1_identityawareproxyoauthservice_brand_create]

import (
	"context"
	"encoding/json"
	"fmt"
	"io"
	"net/http"
	"strconv"

	iap "cloud.google.com/go/iap/apiv1"
	iappb "cloud.google.com/go/iap/apiv1/iappb"
	"cloud.google.com/go/compute/metadata"
	"golang.org/x/oauth2/google"
	"google.golang.org/grpc/codes"
	"google.golang.org/grpc/status"
)

// createBrand creates an OAuth brand for the specified Google Cloud project.
func createBrand(ctx context.Context, w io.Writer, projectID string) error {
	parent := fmt.Sprintf("projects/%s", projectID)
	if _, err := strconv.ParseInt(projectID, 10, 64); err != nil && metadata.OnGCE() {
		if currProj, err := metadata.ProjectID(); err == nil && currProj == projectID {
			if num, err := metadata.NumericProjectID(); err == nil && num != "" {
				parent = fmt.Sprintf("projects/%s", num)
			}
		}
	}

	supportEmail := "support@example.com"
	if creds, err := google.FindDefaultCredentials(ctx); err == nil {
		var credJSON struct {
			ClientEmail string `json:"client_email"`
		}
		if err := json.Unmarshal(creds.JSON, &credJSON); err == nil && credJSON.ClientEmail != "" {
			supportEmail = credJSON.ClientEmail
		} else if metadata.OnGCE() {
			if email, err := metadata.Email("default"); err == nil && email != "" {
				supportEmail = email
			}
		} else if creds.TokenSource != nil {
			if tok, err := creds.TokenSource.Token(); err == nil && tok.AccessToken != "" {
				req, err := http.NewRequestWithContext(ctx, http.MethodGet, "https://oauth2.googleapis.com/tokeninfo?access_token="+tok.AccessToken, nil)
				if err == nil {
					if resp, err := http.DefaultClient.Do(req); err == nil {
						defer resp.Body.Close()
						var info struct {
							Email string `json:"email"`
						}
						if err := json.NewDecoder(resp.Body).Decode(&info); err == nil && info.Email != "" {
							supportEmail = info.Email
						}
					}
				}
			}
		}
	}

	brand := &iappb.Brand{
		ApplicationTitle: "Sample Application",
		SupportEmail:     supportEmail,
	}

	client, err := iap.NewIdentityAwareProxyOAuthClient(ctx)
	if err != nil {
		return fmt.Errorf("creating IdentityAwareProxyOAuthClient: %w", err)
	}
	defer client.Close()

	req := &iappb.CreateBrandRequest{
		Parent: parent,
		Brand:  brand,
	}

	resp, err := client.CreateBrand(ctx, req)
	if err != nil {
		if status.Code(err) == codes.AlreadyExists {
			// A project can only have one OAuth brand and brands cannot be deleted.
			listResp, listErr := client.ListBrands(ctx, &iappb.ListBrandsRequest{
				Parent: parent,
			})
			if listErr == nil && len(listResp.GetBrands()) > 0 {
				fmt.Fprintf(w, "Created brand: %s\n", listResp.GetBrands()[0].GetName())
				return nil
			}
		}
		return fmt.Errorf("creating brand in project %q: %w", projectID, err)
	}

	fmt.Fprintf(w, "Created brand: %s\n", resp.GetName())

	return nil
}

// [END iap_v1_identityawareproxyoauthservice_brand_create]