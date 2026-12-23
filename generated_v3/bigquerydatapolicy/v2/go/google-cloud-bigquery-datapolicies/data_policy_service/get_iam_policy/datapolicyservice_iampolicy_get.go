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

// [START bigquerydatapolicy_v2_datapolicyservice_iampolicy_get]

import (
	"context"
	"fmt"
	"io"

	bigquerydatapolicy "cloud.google.com/go/bigquery/datapolicies/apiv2"
	iampb "cloud.google.com/go/iam/apiv1/iampb"
)

// getIamPolicy retrieves the IAM access control policy for a data policy resource.
func getIamPolicy(ctx context.Context, w io.Writer, projectID string, locationID string, dataPolicyID string) error {
	resource := fmt.Sprintf("projects/%s/locations/%s/dataPolicies/%s", projectID, locationID, dataPolicyID)

	client, err := bigquerydatapolicy.NewDataPolicyClient(ctx)
	if err != nil {
		return fmt.Errorf("NewDataPolicyClient failed: %w", err)
	}
	defer client.Close()

	req := &iampb.GetIamPolicyRequest{
		Resource: resource,
	}

	policy, err := client.GetIamPolicy(ctx, req)
	if err != nil {
		return fmt.Errorf("GetIamPolicy failed: %w", err)
	}

	fmt.Fprintf(w, "Retrieved IAM policy for resource: %s\n", resource)
	for _, binding := range policy.GetBindings() {
		fmt.Fprintf(w, "Role: %s, Members: %v\n", binding.GetRole(), binding.GetMembers())
	}

	return nil
}

// [END bigquerydatapolicy_v2_datapolicyservice_iampolicy_get]