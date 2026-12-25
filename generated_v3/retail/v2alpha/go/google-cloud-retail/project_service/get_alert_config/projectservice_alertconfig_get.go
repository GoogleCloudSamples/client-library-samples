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

// [START retail_v2alpha_projectservice_alertconfig_get]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2alpha"
	retailpb "cloud.google.com/go/retail/apiv2alpha/retailpb"
)

// getAlertConfig gets the alert configuration for the specified project.
func getAlertConfig(ctx context.Context, w io.Writer, projectID string) error {
	name := fmt.Sprintf("projects/%s/alertConfig", projectID)

	client, err := retail.NewProjectClient(ctx)
	if err != nil {
		return fmt.Errorf("creating retail project client: %w", err)
	}
	defer client.Close()

	req := &retailpb.GetAlertConfigRequest{
		Name: name,
	}

	resp, err := client.GetAlertConfig(ctx, req)
	if err != nil {
		return fmt.Errorf("getting alert config %q in project %q: %w", name, projectID, err)
	}

	fmt.Fprintf(w, "Retrieved alert config: %s\n", resp.GetName())
	return nil
}

// [END retail_v2alpha_projectservice_alertconfig_get]