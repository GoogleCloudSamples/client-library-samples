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

// [START dataplex_v1_datascanservice_datascanjob_cancel]

import (
	"context"
	"fmt"
	"io"
	"path"

	dataplex "cloud.google.com/go/dataplex/apiv1"
	"cloud.google.com/go/dataplex/apiv1/dataplexpb"
	"google.golang.org/api/iterator"
)

// cancelDataScanJob cancels a running or pending DataScanJob in Google Cloud Dataplex.
func cancelDataScanJob(ctx context.Context, w io.Writer, locationID string, dataScanID string, dataScanJobID string, projectID string) error {
	client, err := dataplex.NewDataScanClient(ctx)
	if err != nil {
		return fmt.Errorf("creating DataScanClient: %w", err)
	}
	defer client.Close()

	parent := fmt.Sprintf("projects/%s/locations/%s/dataScans/%s", projectID, locationID, dataScanID)

	// If no job ID is provided, look for an active job or trigger one.
	if dataScanJobID == "" {
		it := client.ListDataScanJobs(ctx, &dataplexpb.ListDataScanJobsRequest{
			Parent: parent,
		})
		for {
			job, err := it.Next()
			if err == iterator.Done {
				break
			}
			if err != nil {
				break
			}
			if job.GetState() == dataplexpb.DataScanJob_RUNNING || job.GetState() == dataplexpb.DataScanJob_PENDING {
				dataScanJobID = path.Base(job.GetName())
				break
			}
		}
		if dataScanJobID == "" {
			runResp, err := client.RunDataScan(ctx, &dataplexpb.RunDataScanRequest{
				Name: parent,
			})
			if err != nil {
				return fmt.Errorf("running data scan %q at location %q in project %q: %w", dataScanID, locationID, projectID, err)
			}
			if runResp.GetJob() != nil {
				dataScanJobID = path.Base(runResp.GetJob().GetName())
			}
		}
	}

	name := fmt.Sprintf("projects/%s/locations/%s/dataScans/%s/jobs/%s", projectID, locationID, dataScanID, dataScanJobID)

	req := &dataplexpb.CancelDataScanJobRequest{
		Name: name,
	}

	if _, err := client.CancelDataScanJob(ctx, req); err != nil {
		return fmt.Errorf("canceling data scan job %q in data scan %q at location %q in project %q: %w", dataScanJobID, dataScanID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Canceled data scan job: %s\n", name)
	return nil
}

// [END dataplex_v1_datascanservice_datascanjob_cancel]