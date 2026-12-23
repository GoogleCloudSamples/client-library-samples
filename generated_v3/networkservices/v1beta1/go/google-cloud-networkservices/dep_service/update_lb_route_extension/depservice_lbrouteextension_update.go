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

// [START networkservices_v1beta1_depservice_lbrouteextension_update]

import (
	"context"
	"fmt"
	"io"

	networkservices "cloud.google.com/go/networkservices/apiv1beta1"
	networkservicespb "cloud.google.com/go/networkservices/apiv1beta1/networkservicespb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateLbRouteExtension updates an existing LbRouteExtension resource.
func updateLbRouteExtension(ctx context.Context, w io.Writer, projectID string, locationID string, lbRouteExtensionID string) error {
	lbRouteExtension := &networkservicespb.LbRouteExtension{
		Name:        fmt.Sprintf("projects/%s/locations/%s/lbRouteExtensions/%s", projectID, locationID, lbRouteExtensionID),
		Description: "Updated description",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	client, err := networkservices.NewDepClient(ctx)
	if err != nil {
		return fmt.Errorf("creating DepClient: %w", err)
	}
	defer client.Close()

	req := &networkservicespb.UpdateLbRouteExtensionRequest{
		UpdateMask:       updateMask,
		LbRouteExtension: lbRouteExtension,
	}

	op, err := client.UpdateLbRouteExtension(ctx, req)
	if err != nil {
		return fmt.Errorf("updating LbRouteExtension %q in project %q, location %q: %w", lbRouteExtensionID, projectID, locationID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for LbRouteExtension %q update in project %q, location %q: %w", lbRouteExtensionID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Updated LbRouteExtension: %s\n", resp.GetName())
	return nil
}

// [END networkservices_v1beta1_depservice_lbrouteextension_update]