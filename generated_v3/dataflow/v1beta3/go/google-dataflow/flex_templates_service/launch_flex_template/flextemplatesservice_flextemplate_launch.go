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

// [START dataflow_v1beta3_flextemplatesservice_launch_flex_template]

import (
	"context"
	"fmt"
	"io"

	dataflow "cloud.google.com/go/dataflow/apiv1beta3"
	"cloud.google.com/go/dataflow/apiv1beta3/dataflowpb"
)

// launchFlexTemplate launches a Dataflow Flex Template job using the FlexTemplatesService API.
func launchFlexTemplate(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	client, err := dataflow.NewFlexTemplatesClient(ctx)
	if err != nil {
		return fmt.Errorf("creating dataflow flex templates client: %w", err)
	}
	defer client.Close()

	containerSpec := &dataflowpb.ContainerSpec{
		Image: "gcr.io/dataflow-templates-base/java8-template-launcher-base",
		SdkInfo: &dataflowpb.SDKInfo{
			Language: dataflowpb.SDKInfo_JAVA,
		},
	}

	launchParameter := &dataflowpb.LaunchFlexTemplateParameter{
		JobName: "example-flex-job",
		Template: &dataflowpb.LaunchFlexTemplateParameter_ContainerSpec{
			ContainerSpec: containerSpec,
		},
	}

	req := &dataflowpb.LaunchFlexTemplateRequest{
		ProjectId:       projectID,
		Location:        locationID,
		LaunchParameter: launchParameter,
	}

	resp, err := client.LaunchFlexTemplate(ctx, req)
	if err != nil {
		return fmt.Errorf("launching flex template job %q in project %q, location %q: %w", launchParameter.GetJobName(), projectID, locationID, err)
	}

	fmt.Fprintf(w, "Launched job: %s\n", resp.GetJob().GetId())
	return nil
}

// [END dataflow_v1beta3_flextemplatesservice_launch_flex_template]