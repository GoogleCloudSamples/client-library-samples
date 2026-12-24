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

// [START analyticshub_v1beta1_analyticshubservice_dataexchange_get]

import (
	"context"
	"fmt"
	"io"

	dataexchange "cloud.google.com/go/bigquery/dataexchange/apiv1beta1"
	"cloud.google.com/go/bigquery/dataexchange/apiv1beta1/dataexchangepb"
)

// getDataExchange retrieves details of a data exchange.
func getDataExchange(ctx context.Context, w io.Writer, projectID string, locationID string, dataExchangeID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/dataExchanges/%s", projectID, locationID, dataExchangeID)

	client, err := dataexchange.NewAnalyticsHubClient(ctx)
	if err != nil {
		return fmt.Errorf("creating AnalyticsHubClient: %w", err)
	}
	defer client.Close()

	req := &dataexchangepb.GetDataExchangeRequest{
		Name: name,
	}

	response, err := client.GetDataExchange(ctx, req)
	if err != nil {
		return fmt.Errorf("getting data exchange %q in project %q, location %q: %w", dataExchangeID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Retrieved data exchange: %s\n", response.GetName())
	return nil
}

// [END analyticshub_v1beta1_analyticshubservice_dataexchange_get]