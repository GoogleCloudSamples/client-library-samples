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

// [START securesourcemanager_v1_securesourcemanager_hook_update]

import (
	"context"
	"fmt"
	"io"

	securesourcemanager "cloud.google.com/go/securesourcemanager/apiv1"
	securesourcemanagerpb "cloud.google.com/go/securesourcemanager/apiv1/securesourcemanagerpb"
	fieldmaskpb "google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateHook updates the configuration of an existing repository webhook.
func updateHook(ctx context.Context, w io.Writer, projectID string, locationID string, repositoryID string, hookID string) error {
	client, err := securesourcemanager.NewRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	hook := &securesourcemanagerpb.Hook{
		Name:     fmt.Sprintf("projects/%s/locations/%s/repositories/%s/hooks/%s", projectID, locationID, repositoryID, hookID),
		Disabled: true,
	}

	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"disabled"},
	}

	req := &securesourcemanagerpb.UpdateHookRequest{
		Hook:       hook,
		UpdateMask: updateMask,
	}

	op, err := client.UpdateHook(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateHook failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for UpdateHook operation failed: %w", err)
	}

	fmt.Fprintf(w, "Updated hook: %s\n", resp.GetName())
	return nil
}

// [END securesourcemanager_v1_securesourcemanager_hook_update]