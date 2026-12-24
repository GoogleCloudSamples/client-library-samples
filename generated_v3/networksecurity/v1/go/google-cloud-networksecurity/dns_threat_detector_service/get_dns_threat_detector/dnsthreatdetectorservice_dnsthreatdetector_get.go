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

// [START networksecurity_v1_dnsthreatdetectorservice_dnsthreatdetector_get]

import (
	"context"
	"fmt"
	"io"

	networksecurity "cloud.google.com/go/networksecurity/apiv1"
	networksecuritypb "cloud.google.com/go/networksecurity/apiv1/networksecuritypb"
)

// getDnsThreatDetector retrieves an existing DNS Threat Detector resource.
func getDnsThreatDetector(ctx context.Context, w io.Writer, projectID string, locationID string, dnsThreatDetectorID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/dnsThreatDetectors/%s", projectID, locationID, dnsThreatDetectorID)

	client, err := networksecurity.NewDnsThreatDetectorClient(ctx)
	if err != nil {
		return fmt.Errorf("NewDnsThreatDetectorClient failed: %w", err)
	}
	defer client.Close()

	req := &networksecuritypb.GetDnsThreatDetectorRequest{
		Name: name,
	}

	resp, err := client.GetDnsThreatDetector(ctx, req)
	if err != nil {
		return fmt.Errorf("GetDnsThreatDetector failed: %w", err)
	}

	fmt.Fprintf(w, "Retrieved DNS Threat Detector: %s\n", resp.GetName())
	fmt.Fprintf(w, "Provider: %s\n", resp.GetProvider())

	return nil
}

// [END networksecurity_v1_dnsthreatdetectorservice_dnsthreatdetector_get]