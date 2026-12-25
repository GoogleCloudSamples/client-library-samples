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

// [START datacatalog_v1_datacatalog_retrieve_effective_config]

import (
	"context"
	"fmt"
	"io"
	"os"

	datacatalog "cloud.google.com/go/datacatalog/apiv1"
	datacatalogpb "cloud.google.com/go/datacatalog/apiv1/datacatalogpb"
)

// retrieveEffectiveConfig retrieves the effective configuration for an organization or project.
func retrieveEffectiveConfig(ctx context.Context, w io.Writer, organizationID string, locationID string) error {
	name := fmt.Sprintf("organizations/%s/locations/%s", organizationID, locationID)
	if organizationID == "" {
		if projectID := os.Getenv("GOOGLE_CLOUD_PROJECT"); projectID != "" {
			name = fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
		} else if projectID := os.Getenv("PROJECT_ID"); projectID != "" {
			name = fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
		}
	}

	client, err := datacatalog.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating datacatalog client: %w", err)
	}
	defer client.Close()

	req := &datacatalogpb.RetrieveEffectiveConfigRequest{
		Name: name,
	}

	resp, err := client.RetrieveEffectiveConfig(ctx, req)
	if err != nil {
		return fmt.Errorf("retrieving effective config for %q: %w", name, err)
	}

	fmt.Fprintf(w, "Retrieved effective config for %s: %v\n", name, resp)
	return nil
}

// [END datacatalog_v1_datacatalog_retrieve_effective_config]