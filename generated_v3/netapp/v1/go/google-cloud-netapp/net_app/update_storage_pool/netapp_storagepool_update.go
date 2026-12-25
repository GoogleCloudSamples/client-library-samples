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

// [START netapp_v1_netapp_storagepool_update]

import (
	"context"
	"fmt"
	"io"

	netapp "cloud.google.com/go/netapp/apiv1"
	netapppb "cloud.google.com/go/netapp/apiv1/netapppb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateStoragePool updates an existing NetApp storage pool.
func updateStoragePool(ctx context.Context, w io.Writer, projectID string, locationID string, storagePoolID string) error {
	storagePool := &netapppb.StoragePool{
		Name:        fmt.Sprintf("projects/%s/locations/%s/storagePools/%s", projectID, locationID, storagePoolID),
		Description: "Updated description via NetApp UpdateStoragePool sample",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	client, err := netapp.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &netapppb.UpdateStoragePoolRequest{
		UpdateMask:  updateMask,
		StoragePool: storagePool,
	}

	op, err := client.UpdateStoragePool(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateStoragePool failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Updated storage pool: %s\n", resp.GetName())
	return nil
}

// [END netapp_v1_netapp_storagepool_update]