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

// [START storage_v2_storagecontrol_test_iam_permissions]

import (
	"context"
	"fmt"
	"io"

	"cloud.google.com/go/iam/apiv1/iampb"
	storage "cloud.google.com/go/storage/control/apiv2"
)

// testIamPermissions tests whether the caller holds the specified permissions on a bucket.
func testIamPermissions(ctx context.Context, w io.Writer, bucketID string) error {
	permissions := []string{
		"storage.buckets.get",
		"storage.buckets.update",
	}
	resource := fmt.Sprintf("projects/_/buckets/%s", bucketID)

	client, err := storage.NewStorageControlClient(ctx)
	if err != nil {
		return fmt.Errorf("NewStorageControlClient (bucket=%s): %w", bucketID, err)
	}
	defer client.Close()

	req := &iampb.TestIamPermissionsRequest{
		Resource:    resource,
		Permissions: permissions,
	}

	resp, err := client.TestIamPermissions(ctx, req)
	if err != nil {
		return fmt.Errorf("TestIamPermissions (resource=%s): %w", resource, err)
	}

	fmt.Fprintf(w, "Allowed permissions: %v\n", resp.GetPermissions())

	return nil
}

// [END storage_v2_storagecontrol_test_iam_permissions]
