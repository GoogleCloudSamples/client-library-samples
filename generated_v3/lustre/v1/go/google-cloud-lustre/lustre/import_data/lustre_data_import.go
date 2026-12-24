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

// [START lustre_v1_lustre_import_data]

import (
	"context"
	"fmt"
	"io"

	lustre "cloud.google.com/go/lustre/apiv1"
	lustrepb "cloud.google.com/go/lustre/apiv1/lustrepb"
)

// importData imports data from a Cloud Storage bucket into a Managed Lustre instance.
func importData(ctx context.Context, w io.Writer, projectID string, locationID string, instanceID string, gcsURI string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/instances/%s", projectID, locationID, instanceID)

	client, err := lustre.NewRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &lustrepb.ImportDataRequest{
		Name: name,
		Source: &lustrepb.ImportDataRequest_GcsPath{
			GcsPath: &lustrepb.GcsPath{
				Uri: gcsURI,
			},
		},
	}

	op, err := client.ImportData(ctx, req)
	if err != nil {
		return fmt.Errorf("ImportData failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Imported data from %s into %s: %v\n", gcsURI, name, resp)
	return nil
}

// [END lustre_v1_lustre_import_data]