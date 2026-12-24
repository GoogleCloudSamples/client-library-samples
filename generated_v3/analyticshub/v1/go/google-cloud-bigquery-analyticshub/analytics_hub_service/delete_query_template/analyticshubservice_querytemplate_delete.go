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

// [START analyticshub_v1_analyticshubservice_querytemplate_delete]

import (
	"context"
	"fmt"
	"io"

	analyticshub "cloud.google.com/go/bigquery/analyticshub/apiv1"
	analyticshubpb "cloud.google.com/go/bigquery/analyticshub/apiv1/analyticshubpb"
)

// deleteQueryTemplate deletes an existing query template from a data exchange.
func deleteQueryTemplate(ctx context.Context, w io.Writer, projectID string, locationID string, dataExchangeID string, queryTemplateID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/dataExchanges/%s/queryTemplates/%s", projectID, locationID, dataExchangeID, queryTemplateID)

	client, err := analyticshub.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("analyticshub.NewClient: %w", err)
	}
	defer client.Close()

	req := &analyticshubpb.DeleteQueryTemplateRequest{
		Name: name,
	}

	if err := client.DeleteQueryTemplate(ctx, req); err != nil {
		return fmt.Errorf("DeleteQueryTemplate: %w", err)
	}

	fmt.Fprintf(w, "Deleted query template: %s\n", name)
	return nil
}

// [END analyticshub_v1_analyticshubservice_querytemplate_delete]