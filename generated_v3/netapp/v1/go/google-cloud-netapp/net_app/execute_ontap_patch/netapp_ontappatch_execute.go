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

// [START netapp_v1_netapp_execute_ontap_patch]

import (
	"context"
	"fmt"
	"io"
	"strings"

	netapp "cloud.google.com/go/netapp/apiv1"
	"cloud.google.com/go/netapp/apiv1/netapppb"
	"google.golang.org/protobuf/types/known/structpb"
)

// Use the ExecuteOntapPatch method.
func executeOntapPatch(ctx context.Context, w io.Writer, locationID string, storagePoolID string, ontapResourcePath string, projectID string) error {
	ontapPath := fmt.Sprintf("projects/%s/locations/%s/storagePools/%s/ontap/%s",
		projectID, locationID, storagePoolID, strings.TrimPrefix(ontapResourcePath, "/"))
	body, err := structpb.NewStruct(map[string]any{
		"comment": "Updated via ONTAP REST API",
	})
	if err != nil {
		return fmt.Errorf("failed to create request body: %w", err)
	}

	client, err := netapp.NewRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &netapppb.ExecuteOntapPatchRequest{
		OntapPath: ontapPath,
		Body:      body,
	}

	resp, err := client.ExecuteOntapPatch(ctx, req)
	if err != nil {
		return fmt.Errorf("ExecuteOntapPatch failed: %w", err)
	}

	fmt.Fprintf(w, "ExecuteOntapPatch succeeded: %v\n", resp)
	return nil
}

// [END netapp_v1_netapp_execute_ontap_patch]