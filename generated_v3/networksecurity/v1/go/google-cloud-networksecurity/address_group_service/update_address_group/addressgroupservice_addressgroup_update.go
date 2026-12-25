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

// [START networksecurity_v1_addressgroupservice_addressgroup_update]

import (
	"context"
	"fmt"
	"io"

	networksecurity "cloud.google.com/go/networksecurity/apiv1"
	"cloud.google.com/go/networksecurity/apiv1/networksecuritypb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateAddressGroup updates the description of an existing address group.
func updateAddressGroup(ctx context.Context, w io.Writer, projectID string, locationID string, addressGroupID string) error {
	addressGroup := &networksecuritypb.AddressGroup{
		Name:        fmt.Sprintf("projects/%s/locations/%s/addressGroups/%s", projectID, locationID, addressGroupID),
		Description: "Updated address group description",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	client, err := networksecurity.NewAddressGroupClient(ctx)
	if err != nil {
		return fmt.Errorf("creating AddressGroupClient: %w", err)
	}
	defer client.Close()

	req := &networksecuritypb.UpdateAddressGroupRequest{
		AddressGroup: addressGroup,
		UpdateMask:   updateMask,
	}

	op, err := client.UpdateAddressGroup(ctx, req)
	if err != nil {
		return fmt.Errorf("updating address group %q in location %q in project %q: %w", addressGroupID, locationID, projectID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for address group %q update in location %q in project %q: %w", addressGroupID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Updated address group: %s\n", resp.GetName())
	return nil
}

// [END networksecurity_v1_addressgroupservice_addressgroup_update]