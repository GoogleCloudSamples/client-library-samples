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

// [START networkservices_v1beta1_depservice_extensionbinding_update]

import (
	"context"
	"fmt"
	"io"

	networkservices "cloud.google.com/go/networkservices/apiv1beta1"
	networkservicespb "cloud.google.com/go/networkservices/apiv1beta1/networkservicespb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateExtensionBinding updates the description of an existing ExtensionBinding resource.
func updateExtensionBinding(ctx context.Context, w io.Writer, projectID string, locationID string, extensionBindingID string) error {
	client, err := networkservices.NewDepClient(ctx)
	if err != nil {
		return fmt.Errorf("NewDepClient failed: %w", err)
	}
	defer client.Close()

	extensionBinding := &networkservicespb.ExtensionBinding{
		Name:        fmt.Sprintf("projects/%s/locations/%s/extensionBindings/%s", projectID, locationID, extensionBindingID),
		Description: "Updated description for extension binding",
	}

	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	req := &networkservicespb.UpdateExtensionBindingRequest{
		ExtensionBinding: extensionBinding,
		UpdateMask:       updateMask,
	}

	op, err := client.UpdateExtensionBinding(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateExtensionBinding failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Updated extension binding: %s\n", resp.GetName())
	return nil
}

// [END networkservices_v1beta1_depservice_extensionbinding_update]