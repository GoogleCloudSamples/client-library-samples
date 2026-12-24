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

// [START netapp_v1_netapp_kmsconfig_delete]

import (
	"context"
	"fmt"
	"io"

	netapp "cloud.google.com/go/netapp/apiv1"
	netapppb "cloud.google.com/go/netapp/apiv1/netapppb"
)

// deleteKmsConfig deletes an existing Cloud NetApp Volumes KMS configuration.
func deleteKmsConfig(ctx context.Context, w io.Writer, projectID string, locationID string, kmsConfigID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/kmsConfigs/%s", projectID, locationID, kmsConfigID)

	client, err := netapp.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &netapppb.DeleteKmsConfigRequest{
		Name: name,
	}

	// DeleteKmsConfig starts a long-running operation.
	op, err := client.DeleteKmsConfig(ctx, req)
	if err != nil {
		return fmt.Errorf("DeleteKmsConfig failed: %w", err)
	}

	// Wait for the deletion operation to complete.
	if err := op.Wait(ctx); err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Deleted KMS config: %s\n", name)

	return nil
}

// [END netapp_v1_netapp_kmsconfig_delete]