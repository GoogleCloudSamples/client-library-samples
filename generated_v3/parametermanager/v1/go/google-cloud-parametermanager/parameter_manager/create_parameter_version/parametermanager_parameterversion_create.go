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

// [START parametermanager_v1_parametermanager_parameterversion_create]

import (
	"context"
	"fmt"
	"io"

	parametermanager "cloud.google.com/go/parametermanager/apiv1"
	parametermanagerpb "cloud.google.com/go/parametermanager/apiv1/parametermanagerpb"
)

// createParameterVersion creates a new parameter version for the specified parameter.
func createParameterVersion(ctx context.Context, w io.Writer, projectID string, locationID string, parameterID string, parameterVersionID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/parameters/%s", projectID, locationID, parameterID)
	parameterVersion := &parametermanagerpb.ParameterVersion{
		Payload: &parametermanagerpb.ParameterVersionPayload{
			Data: []byte("example-parameter-value"),
		},
	}

	client, err := parametermanager.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	req := &parametermanagerpb.CreateParameterVersionRequest{
		Parent:             parent,
		ParameterVersionId: parameterVersionID,
		ParameterVersion:   parameterVersion,
	}

	resp, err := client.CreateParameterVersion(ctx, req)
	if err != nil {
		return fmt.Errorf("creating parameter version %q for parameter %q in location %q in project %q: %w", parameterVersionID, parameterID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Created parameter version: %s\n", resp.GetName())

	return nil
}

// [END parametermanager_v1_parametermanager_parameterversion_create]