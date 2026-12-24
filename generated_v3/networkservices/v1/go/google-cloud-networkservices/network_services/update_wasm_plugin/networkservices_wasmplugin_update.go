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

// [START networkservices_v1_networkservices_wasmplugin_update]

import (
	"context"
	"fmt"
	"io"

	networkservices "cloud.google.com/go/networkservices/apiv1"
	networkservicespb "cloud.google.com/go/networkservices/apiv1/networkservicespb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateWasmPlugin updates an existing WasmPlugin resource.
func updateWasmPlugin(ctx context.Context, w io.Writer, projectID string, locationID string, wasmPluginID string) error {
	wasmPlugin := &networkservicespb.WasmPlugin{
		Name:        fmt.Sprintf("projects/%s/locations/%s/wasmPlugins/%s", projectID, locationID, wasmPluginID),
		Description: "Updated description for WasmPlugin",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	client, err := networkservices.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &networkservicespb.UpdateWasmPluginRequest{
		UpdateMask: updateMask,
		WasmPlugin: wasmPlugin,
	}

	op, err := client.UpdateWasmPlugin(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateWasmPlugin failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("operation wait failed: %w", err)
	}

	fmt.Fprintf(w, "Updated WasmPlugin: %s\n", resp.GetName())
	return nil
}

// [END networkservices_v1_networkservices_wasmplugin_update]