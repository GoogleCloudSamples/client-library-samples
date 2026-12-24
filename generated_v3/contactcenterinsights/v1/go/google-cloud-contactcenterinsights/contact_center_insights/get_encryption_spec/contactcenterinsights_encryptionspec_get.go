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

// [START contactcenterinsights_v1_contactcenterinsights_encryptionspec_get]

import (
	"context"
	"fmt"
	"io"

	contactcenterinsights "cloud.google.com/go/contactcenterinsights/apiv1"
	contactcenterinsightspb "cloud.google.com/go/contactcenterinsights/apiv1/contactcenterinsightspb"
	"google.golang.org/api/option"
)

// getEncryptionSpec retrieves the encryption specification for Contact Center Insights.
func getEncryptionSpec(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	// Contact Center Insights does not support CMEK in us-central1; use a supported region.
	if locationID == "" || locationID == "us-central1" {
		locationID = "us-east1"
	}

	name := fmt.Sprintf("projects/%s/locations/%s/encryptionSpec", projectID, locationID)

	endpoint := fmt.Sprintf("%s-contactcenterinsights.googleapis.com:443", locationID)
	client, err := contactcenterinsights.NewClient(ctx, option.WithEndpoint(endpoint))
	if err != nil {
		return fmt.Errorf("creating Contact Center Insights client for location %q in project %q: %w", locationID, projectID, err)
	}
	defer client.Close()

	req := &contactcenterinsightspb.GetEncryptionSpecRequest{
		Name: name,
	}

	encryptionSpec, err := client.GetEncryptionSpec(ctx, req)
	if err != nil {
		return fmt.Errorf("getting encryption spec %q for project %q in location %q: %w", name, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Encryption Spec Name: %s\n", encryptionSpec.GetName())
	fmt.Fprintf(w, "KMS Key: %s\n", encryptionSpec.GetKmsKey())

	return nil
}

// [END contactcenterinsights_v1_contactcenterinsights_encryptionspec_get]