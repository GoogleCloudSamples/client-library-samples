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

// [START cloudkms_v1_hsmmanagement_singletenanthsminstance_get]

import (
	"context"
	"fmt"
	"io"

	"cloud.google.com/go/kms/apiv1"
	"cloud.google.com/go/kms/apiv1/kmspb"
)

// Use the GetSingleTenantHsmInstance method.
func getSingleTenantHsmInstance(ctx context.Context, w io.Writer, projectID string, locationID string, singleTenantHsmInstanceID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/singleTenantHsmInstances/%s", projectID, locationID, singleTenantHsmInstanceID)

	client, err := kms.NewHsmManagementClient(ctx)
	if err != nil {
		return fmt.Errorf("creating HsmManagementClient: %w", err)
	}
	defer client.Close()

	req := &kmspb.GetSingleTenantHsmInstanceRequest{
		Name: name,
	}

	instance, err := client.GetSingleTenantHsmInstance(ctx, req)
	if err != nil {
		return fmt.Errorf("getting single-tenant HSM instance %q in location %q and project %q: %w", singleTenantHsmInstanceID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Retrieved single-tenant HSM instance: %s\n", instance.GetName())
	return nil
}

// [END cloudkms_v1_hsmmanagement_singletenanthsminstance_get]