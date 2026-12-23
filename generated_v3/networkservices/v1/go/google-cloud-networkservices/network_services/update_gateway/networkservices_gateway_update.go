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

// [START networkservices_v1_networkservices_gateway_update]

import (
	"context"
	"fmt"
	"io"

	networkservices "cloud.google.com/go/networkservices/apiv1"
	networkservicespb "cloud.google.com/go/networkservices/apiv1/networkservicespb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateGateway updates an existing Gateway resource using a field mask.
func updateGateway(ctx context.Context, w io.Writer, projectID string, locationID string, gatewayID string) error {
	client, err := networkservices.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	gateway := &networkservicespb.Gateway{
		Name:        fmt.Sprintf("projects/%s/locations/%s/gateways/%s", projectID, locationID, gatewayID),
		Description: "Updated gateway description",
		Ports:       []int32{80},
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	req := &networkservicespb.UpdateGatewayRequest{
		Gateway:    gateway,
		UpdateMask: updateMask,
	}

	op, err := client.UpdateGateway(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateGateway failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Updated Gateway: %s\n", resp.GetName())
	return nil
}

// [END networkservices_v1_networkservices_gateway_update]