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

// [START networkservices_v1_networkservices_wasmplugin_create]

import (
	"context"
	"fmt"
	"io"

	networkservices "cloud.google.com/go/networkservices/apiv1"
	networkservicespb "cloud.google.com/go/networkservices/apiv1/networkservicespb"
)

// createWasmPlugin creates a WasmPlugin resource.
func createWasmPlugin(ctx context.Context, w io.Writer, projectID string, wasmPluginID string, locationID string, imageURI string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	mainVersionID := "v1"
	wasmPlugin := &networkservicespb.WasmPlugin{
		Description:   "Example WasmPlugin",
		MainVersionId: mainVersionID,
		Versions: map[string]*networkservicespb.WasmPlugin_VersionDetails{
			mainVersionID: {
				ImageUri: imageURI,
			},
		},
	}

	client, err := networkservices.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &networkservicespb.CreateWasmPluginRequest{
		Parent:       parent,
		WasmPluginId: wasmPluginID,
		WasmPlugin:   wasmPlugin,
	}

	op, err := client.CreateWasmPlugin(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateWasmPlugin failed: %w", err)
	}

	response, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Created WasmPlugin: %s\n", response.GetName())
	return nil
}

// [END networkservices_v1_networkservices_wasmplugin_create]