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

// [START dataform_v1beta1_dataform_releaseconfig_update]

import (
	"context"
	"fmt"
	"io"

	dataform "cloud.google.com/go/dataform/apiv1beta1"
	"cloud.google.com/go/dataform/apiv1beta1/dataformpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateReleaseConfig updates an existing release configuration in Dataform.
func updateReleaseConfig(ctx context.Context, w io.Writer, projectID string, locationID string, repositoryID string, releaseConfigID string) error {
	client, err := dataform.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("dataform.NewClient: %w", err)
	}
	defer client.Close()

	name := fmt.Sprintf("projects/%s/locations/%s/repositories/%s/releaseConfigs/%s", projectID, locationID, repositoryID, releaseConfigID)

	releaseConfig := &dataformpb.ReleaseConfig{
		Name:         name,
		GitCommitish: "release",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"git_commitish"},
	}

	req := &dataformpb.UpdateReleaseConfigRequest{
		UpdateMask:    updateMask,
		ReleaseConfig: releaseConfig,
	}

	resp, err := client.UpdateReleaseConfig(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateReleaseConfig: %w", err)
	}

	fmt.Fprintf(w, "Updated release config: %s\n", resp.GetName())
	return nil
}

// [END dataform_v1beta1_dataform_releaseconfig_update]
