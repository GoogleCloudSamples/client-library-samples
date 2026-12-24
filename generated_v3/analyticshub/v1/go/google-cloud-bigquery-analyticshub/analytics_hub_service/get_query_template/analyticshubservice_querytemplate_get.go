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

// [START analyticshub_v1_analyticshubservice_querytemplate_get]

import (
	"context"
	"fmt"
	"io"

	analyticshub "cloud.google.com/go/bigquery/analyticshub/apiv1"
	analyticshubpb "cloud.google.com/go/bigquery/analyticshub/apiv1/analyticshubpb"
)

// Use the GetQueryTemplate method.
func getQueryTemplate(ctx context.Context, w io.Writer, projectID string, locationID string, dataExchangeID string, queryTemplateID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/dataExchanges/%s/queryTemplates/%s", projectID, locationID, dataExchangeID, queryTemplateID)

	client, err := analyticshub.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &analyticshubpb.GetQueryTemplateRequest{
		Name: name,
	}

	response, err := client.GetQueryTemplate(ctx, req)
	if err != nil {
		return fmt.Errorf("GetQueryTemplate failed: %w", err)
	}

	fmt.Fprintf(w, "Retrieved query template: %s\n", response.GetName())
	if response.GetCreateTime() != nil {
		fmt.Fprintf(w, "Create Time: %s\n", response.GetCreateTime().AsTime().Format("2006-01-02T15:04:05Z07:00"))
	}
	fmt.Fprintf(w, "Display Name: %s\n", response.GetDisplayName())
	fmt.Fprintf(w, "State: %s\n", response.GetState().String())

	return nil
}

// [END analyticshub_v1_analyticshubservice_querytemplate_get]