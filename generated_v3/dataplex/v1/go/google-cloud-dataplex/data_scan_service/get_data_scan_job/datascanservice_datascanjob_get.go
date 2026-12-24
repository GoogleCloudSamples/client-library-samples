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

// [START dataplex_v1_datascanservice_datascanjob_get]

import (
	"context"
	"fmt"
	"io"

	dataplex "cloud.google.com/go/dataplex/apiv1"
	dataplexpb "cloud.google.com/go/dataplex/apiv1/dataplexpb"
)

// getDataScanJob retrieves the specified DataScanJob.
func getDataScanJob(ctx context.Context, w io.Writer, projectID string, locationID string, dataScanID string, dataScanJobID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/dataScans/%s/jobs/%s", projectID, locationID, dataScanID, dataScanJobID)

	client, err := dataplex.NewDataScanClient(ctx)
	if err != nil {
		return fmt.Errorf("creating DataScanClient: %w", err)
	}
	defer client.Close()

	req := &dataplexpb.GetDataScanJobRequest{
		Name: name,
		View: dataplexpb.GetDataScanJobRequest_FULL,
	}

	job, err := client.GetDataScanJob(ctx, req)
	if err != nil {
		return fmt.Errorf("getting data scan job %q for scan %q in project %q (location %q): %w", dataScanJobID, dataScanID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Retrieved data scan job: %s\nState: %s\n", job.GetName(), job.GetState())
	return nil
}

// [END dataplex_v1_datascanservice_datascanjob_get]