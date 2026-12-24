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

// [START storageinsights_v1_storageinsights_reportdetails_list]

import (
	"context"
	"fmt"
	"io"

	storageinsights "cloud.google.com/go/storageinsights/apiv1"
	"cloud.google.com/go/storageinsights/apiv1/storageinsightspb"
	"google.golang.org/api/iterator"
)

// listReportDetails retrieves and prints report details for a storage insights report configuration.
func listReportDetails(ctx context.Context, w io.Writer, projectID string, locationID string, reportConfigID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/reportConfigs/%s", projectID, locationID, reportConfigID)

	client, err := storageinsights.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating storageinsights client: %w", err)
	}
	defer client.Close()

	req := &storageinsightspb.ListReportDetailsRequest{
		Parent: parent,
	}

	it := client.ListReportDetails(ctx, req)
	var count int
	for {
		resp, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("listing report details for report config %q in location %q in project %q: %w", reportConfigID, locationID, projectID, err)
		}
		fmt.Fprintf(w, "Report detail: %s\n", resp.GetName())
		count++
	}

	if count == 0 {
		fmt.Fprintf(w, "No report details found for %s\n", reportConfigID)
	}

	return nil
}

// [END storageinsights_v1_storageinsights_reportdetails_list]