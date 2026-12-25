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

// [START networkservices_v1_depservice_authzextension_delete]

import (
	"context"
	"fmt"
	"io"

	networkservices "cloud.google.com/go/networkservices/apiv1"
	networkservicespb "cloud.google.com/go/networkservices/apiv1/networkservicespb"
)

// deleteAuthzExtension deletes an existing AuthzExtension resource.
func deleteAuthzExtension(ctx context.Context, w io.Writer, projectID string, locationID string, authzExtensionID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/authzExtensions/%s", projectID, locationID, authzExtensionID)

	client, err := networkservices.NewDepClient(ctx)
	if err != nil {
		return fmt.Errorf("creating DepClient: %w", err)
	}
	defer client.Close()

	req := &networkservicespb.DeleteAuthzExtensionRequest{
		Name: name,
	}

	op, err := client.DeleteAuthzExtension(ctx, req)
	if err != nil {
		return fmt.Errorf("deleting authz extension %q in project %q and location %q: %w", authzExtensionID, projectID, locationID, err)
	}

	if err := op.Wait(ctx); err != nil {
		return fmt.Errorf("waiting for deletion of authz extension %q in project %q and location %q: %w", authzExtensionID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Deleted authz extension: %s\n", name)
	return nil
}

// [END networkservices_v1_depservice_authzextension_delete]