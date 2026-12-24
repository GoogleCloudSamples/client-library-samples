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

// [START networksecurity_v1_intercept_interceptendpointgroupassociation_update]

import (
	"context"
	"fmt"
	"io"

	networksecurity "cloud.google.com/go/networksecurity/apiv1"
	"cloud.google.com/go/networksecurity/apiv1/networksecuritypb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateInterceptEndpointGroupAssociation updates the labels of an existing Intercept Endpoint Group Association.
func updateInterceptEndpointGroupAssociation(ctx context.Context, w io.Writer, projectID string, locationID string, interceptEndpointGroupAssociationID string) error {
	interceptEndpointGroupAssociation := &networksecuritypb.InterceptEndpointGroupAssociation{
		Name: fmt.Sprintf("projects/%s/locations/%s/interceptEndpointGroupAssociations/%s", projectID, locationID, interceptEndpointGroupAssociationID),
		Labels: map[string]string{
			"env": "test",
		},
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"labels"},
	}

	client, err := networksecurity.NewInterceptClient(ctx)
	if err != nil {
		return fmt.Errorf("NewInterceptClient failed: %w", err)
	}
	defer client.Close()

	req := &networksecuritypb.UpdateInterceptEndpointGroupAssociationRequest{
		UpdateMask:                        updateMask,
		InterceptEndpointGroupAssociation: interceptEndpointGroupAssociation,
	}

	op, err := client.UpdateInterceptEndpointGroupAssociation(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateInterceptEndpointGroupAssociation failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Updated intercept endpoint group association: %s\n", resp.GetName())
	return nil
}

// [END networksecurity_v1_intercept_interceptendpointgroupassociation_update]