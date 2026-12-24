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

// [START networkservices_v1_depservice_authzextension_update]
import (
	"context"
	"fmt"
	"io"

	networkservices "cloud.google.com/go/networkservices/apiv1"
	networkservicespb "cloud.google.com/go/networkservices/apiv1/networkservicespb"
	fieldmaskpb "google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateAuthzExtension updates an existing AuthzExtension resource.
func updateAuthzExtension(ctx context.Context, w io.Writer, projectID string, locationID string, authzExtensionID string) error {
	client, err := networkservices.NewDepClient(ctx)
	if err != nil {
		return fmt.Errorf("NewDepClient failed: %w", err)
	}
	defer client.Close()

	authzExtension := &networkservicespb.AuthzExtension{
		Name:        fmt.Sprintf("projects/%s/locations/%s/authzExtensions/%s", projectID, locationID, authzExtensionID),
		Description: "Updated description for authorization extension",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	req := &networkservicespb.UpdateAuthzExtensionRequest{
		AuthzExtension: authzExtension,
		UpdateMask:     updateMask,
	}

	op, err := client.UpdateAuthzExtension(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateAuthzExtension failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Updated AuthzExtension: %s\n", resp.GetName())
	return nil
}

// [END networkservices_v1_depservice_authzextension_update]
