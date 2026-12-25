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

// [START parametermanager_v1_parametermanager_render_parameter_version]

import (
	"context"
	"fmt"
	"io"

	parametermanager "cloud.google.com/go/parametermanager/apiv1"
	"cloud.google.com/go/parametermanager/apiv1/parametermanagerpb"
)

// renderParameterVersion renders a parameter version, resolving any secret references.
func renderParameterVersion(ctx context.Context, w io.Writer, projectID string, locationID string, parameterID string, parameterVersionID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/parameters/%s/versions/%s", projectID, locationID, parameterID, parameterVersionID)

	client, err := parametermanager.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	req := &parametermanagerpb.RenderParameterVersionRequest{
		Name: name,
	}

	resp, err := client.RenderParameterVersion(ctx, req)
	if err != nil {
		return fmt.Errorf("rendering parameter version %q for parameter %q in location %q in project %q: %w", parameterVersionID, parameterID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Rendered parameter version %s payload: %s\n", resp.GetParameterVersion(), string(resp.GetPayload().GetData()))

	return nil
}

// [END parametermanager_v1_parametermanager_render_parameter_version]