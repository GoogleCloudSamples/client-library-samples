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

// [START geminidataanalytics_v1beta_datachatservice_query_data]

import (
	"context"
	"fmt"
	"io"

	geminidataanalytics "cloud.google.com/go/geminidataanalytics/apiv1beta"
	geminidataanalyticspb "cloud.google.com/go/geminidataanalytics/apiv1beta/geminidataanalyticspb"
)

// queryData sends a natural language analytical question to translate and execute against a dataset.
func queryData(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	prompt := "What are the top 5 best selling products this month?"

	tableRef := &geminidataanalyticspb.BigQueryTableReference{
		ProjectId: projectID,
		DatasetId: "example_dataset",
		TableId:   "example_table",
	}
	bqRefs := &geminidataanalyticspb.BigQueryTableReferences{
		TableReferences: []*geminidataanalyticspb.BigQueryTableReference{tableRef},
	}
	context := &geminidataanalyticspb.QueryDataContext{
		DatasourceReferences: &geminidataanalyticspb.DatasourceReferences{
			References: &geminidataanalyticspb.DatasourceReferences_Bq{
				Bq: bqRefs,
			},
		},
	}

	client, err := geminidataanalytics.NewDataChatClient(ctx)
	if err != nil {
		return fmt.Errorf("NewDataChatClient failed: %w", err)
	}
	defer client.Close()

	req := &geminidataanalyticspb.QueryDataRequest{
		Parent:  parent,
		Prompt:  prompt,
		Context: context,
	}

	resp, err := client.QueryData(ctx, req)
	if err != nil {
		return fmt.Errorf("QueryData failed: %w", err)
	}

	fmt.Fprintf(w, "QueryData response: %v\n", resp)
	return nil
}

// [END geminidataanalytics_v1beta_datachatservice_query_data]