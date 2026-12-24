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

// [START networksecurity_v1beta1_dnsthreatdetectorservice_dnsthreatdetector_update]

import (
	"context"
	"fmt"
	"io"

	networksecurity "cloud.google.com/go/networksecurity/apiv1beta1"
	"cloud.google.com/go/networksecurity/apiv1beta1/networksecuritypb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateDnsThreatDetector updates the labels of an existing DNS threat detector.
func updateDnsThreatDetector(ctx context.Context, w io.Writer, projectID string, locationID string, dnsThreatDetectorID string) error {
	dnsThreatDetector := &networksecuritypb.DnsThreatDetector{
		Name: fmt.Sprintf("projects/%s/locations/%s/dnsThreatDetectors/%s", projectID, locationID, dnsThreatDetectorID),
		Labels: map[string]string{
			"env": "test",
		},
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"labels"},
	}

	client, err := networksecurity.NewDnsThreatDetectorClient(ctx)
	if err != nil {
		return fmt.Errorf("NewDnsThreatDetectorClient failed: %w", err)
	}
	defer client.Close()

	req := &networksecuritypb.UpdateDnsThreatDetectorRequest{
		DnsThreatDetector: dnsThreatDetector,
		UpdateMask:        updateMask,
	}

	resp, err := client.UpdateDnsThreatDetector(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateDnsThreatDetector failed: %w", err)
	}

	fmt.Fprintf(w, "Updated DNS threat detector: %s\n", resp.GetName())
	return nil
}

// [END networksecurity_v1beta1_dnsthreatdetectorservice_dnsthreatdetector_update]