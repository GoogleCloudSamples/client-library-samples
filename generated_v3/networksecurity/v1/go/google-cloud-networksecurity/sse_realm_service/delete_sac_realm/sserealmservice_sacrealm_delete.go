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

// [START networksecurity_v1_sserealmservice_sacrealm_delete]

import (
	"context"
	"fmt"
	"io"

	networksecurity "cloud.google.com/go/networksecurity/apiv1"
	networksecuritypb "cloud.google.com/go/networksecurity/apiv1/networksecuritypb"
)

// deleteSacRealm deletes a Secure Access Control (SAC) realm resource.
func deleteSacRealm(ctx context.Context, w io.Writer, projectID string, sacRealmID string, locationID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/sacRealms/%s", projectID, locationID, sacRealmID)

	client, err := networksecurity.NewSSERealmClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSSERealmClient failed: %w", err)
	}
	defer client.Close()

	req := &networksecuritypb.DeleteSACRealmRequest{
		Name: name,
	}

	op, err := client.DeleteSACRealm(ctx, req)
	if err != nil {
		return fmt.Errorf("DeleteSACRealm failed: %w", err)
	}

	// Wait for the long-running operation to complete.
	if err := op.Wait(ctx); err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Deleted SAC realm: %s\n", name)
	return nil
}

// [END networksecurity_v1_sserealmservice_sacrealm_delete]