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

// [START dataproc_v1_autoscalingpolicyservice_autoscalingpolicies_list]
import (
	"context"
	"errors"
	"fmt"
	"io"

	dataproc "cloud.google.com/go/dataproc/v2/apiv1"
	"cloud.google.com/go/dataproc/v2/apiv1/dataprocpb"
	"google.golang.org/api/iterator"
	"google.golang.org/api/option"
)

// listAutoscalingPolicies lists autoscaling policies in a given project and location.
func listAutoscalingPolicies(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	endpoint := fmt.Sprintf("%s-dataproc.googleapis.com:443", locationID)
	client, err := dataproc.NewAutoscalingPolicyClient(ctx, option.WithEndpoint(endpoint))
	if err != nil {
		return fmt.Errorf("creating autoscaling policy client: %w", err)
	}
	defer client.Close()

	req := &dataprocpb.ListAutoscalingPoliciesRequest{
		Parent: parent,
	}

	it := client.ListAutoscalingPolicies(ctx, req)
	for {
		policy, err := it.Next()
		if errors.Is(err, iterator.Done) {
			break
		}
		if err != nil {
			return fmt.Errorf("listing autoscaling policies in project %q, location %q: %w", projectID, locationID, err)
		}
		fmt.Fprintf(w, "Autoscaling policy: %s\n", policy.GetName())
	}

	return nil
}

// [END dataproc_v1_autoscalingpolicyservice_autoscalingpolicies_list]