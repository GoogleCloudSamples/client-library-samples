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

// [START bigquerydatapolicy_v2_datapolicyservice_remove_grantees]

import (
	"context"
	"fmt"
	"io"

	bigquerydatapolicy "cloud.google.com/go/bigquery/datapolicies/apiv2"
	datapoliciespb "cloud.google.com/go/bigquery/datapolicies/apiv2/datapoliciespb"
)

// removeGrantees removes specified grantees from an existing data policy.
func removeGrantees(ctx context.Context, w io.Writer, locationID string, dataPolicyID string, projectID string) error {
	dataPolicy := fmt.Sprintf("projects/%s/locations/%s/dataPolicies/%s", projectID, locationID, dataPolicyID)
	grantees := "principal://iam.googleapis.com/projects/-/serviceAccounts/example-sa@example-project.iam.gserviceaccount.com"

	client, err := bigquerydatapolicy.NewDataPolicyClient(ctx)
	if err != nil {
		return fmt.Errorf("NewDataPolicyClient failed: %w", err)
	}
	defer client.Close()

	req := &datapoliciespb.RemoveGranteesRequest{
		DataPolicy: dataPolicy,
		Grantees:   []string{grantees},
	}

	resp, err := client.RemoveGrantees(ctx, req)
	if err != nil {
		return fmt.Errorf("RemoveGrantees: %w", err)
	}

	fmt.Fprintf(w, "Removed grantees from data policy: %s\n", resp.GetName())
	return nil
}

// [END bigquerydatapolicy_v2_datapolicyservice_remove_grantees]