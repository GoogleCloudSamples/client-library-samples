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

// [START securesourcemanager_v1_securesourcemanager_instance_delete]

import (
	"context"
	"fmt"
	"io"

	securesourcemanager "cloud.google.com/go/securesourcemanager/apiv1"
	"cloud.google.com/go/securesourcemanager/apiv1/securesourcemanagerpb"
	"google.golang.org/api/option"
)

// deleteInstance deletes a Secure Source Manager instance.
func deleteInstance(ctx context.Context, w io.Writer, projectID string, locationID string, instanceID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/instances/%s", projectID, locationID, instanceID)
	endpoint := fmt.Sprintf("securesourcemanager.%s.rep.googleapis.com:443", locationID)

	client, err := securesourcemanager.NewClient(ctx, option.WithEndpoint(endpoint))
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &securesourcemanagerpb.DeleteInstanceRequest{
		Name:  name,
		Force: true,
	}

	op, err := client.DeleteInstance(ctx, req)
	if err != nil {
		return fmt.Errorf("DeleteInstance failed: %w", err)
	}

	if err := op.Poll(ctx); err != nil {
		return fmt.Errorf("Poll failed: %w", err)
	}

	fmt.Fprintf(w, "Delete instance operation: %s (done: %t)\n", op.Name(), op.Done())
	return nil
}

// [END securesourcemanager_v1_securesourcemanager_instance_delete]
