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

// [START bigquerydatapolicy_v2beta1_datapolicyservice_datapolicy_get]

import (
	"context"
	"fmt"
	"io"

	datapolicies "cloud.google.com/go/bigquery/datapolicies/apiv2beta1"
	"cloud.google.com/go/bigquery/datapolicies/apiv2beta1/datapoliciespb"
)

// getDataPolicy retrieves an existing BigQuery data policy.
func getDataPolicy(ctx context.Context, w io.Writer, locationID string, dataPolicyID string, projectID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/dataPolicies/%s", projectID, locationID, dataPolicyID)

	client, err := datapolicies.NewDataPolicyClient(ctx)
	if err != nil {
		return fmt.Errorf("creating DataPolicyClient: %w", err)
	}
	defer client.Close()

	req := &datapoliciespb.GetDataPolicyRequest{
		Name: name,
	}

	policy, err := client.GetDataPolicy(ctx, req)
	if err != nil {
		return fmt.Errorf("getting data policy %q in location %q of project %q: %w", dataPolicyID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Retrieved data policy: %s\n", policy.GetName())
	return nil
}

// [END bigquerydatapolicy_v2beta1_datapolicyservice_datapolicy_get]