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

// [START networkservices_v1_depservice_lbrouteextension_delete]

import (
	"context"
	"fmt"
	"io"

	networkservices "cloud.google.com/go/networkservices/apiv1"
	networkservicespb "cloud.google.com/go/networkservices/apiv1/networkservicespb"
)

// deleteLbRouteExtension deletes a load balancer route extension resource.
func deleteLbRouteExtension(ctx context.Context, w io.Writer, projectID string, locationID string, lbRouteExtensionID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/lbRouteExtensions/%s", projectID, locationID, lbRouteExtensionID)

	client, err := networkservices.NewDepClient(ctx)
	if err != nil {
		return fmt.Errorf("creating DepClient: %w", err)
	}
	defer client.Close()

	req := &networkservicespb.DeleteLbRouteExtensionRequest{
		Name: name,
	}

	op, err := client.DeleteLbRouteExtension(ctx, req)
	if err != nil {
		return fmt.Errorf("deleting lb route extension %q in project %q, location %q: %w", lbRouteExtensionID, projectID, locationID, err)
	}

	if err := op.Wait(ctx); err != nil {
		return fmt.Errorf("waiting for lb route extension %q deletion in project %q, location %q: %w", lbRouteExtensionID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Deleted lb route extension: %s\n", name)
	return nil
}

// [END networkservices_v1_depservice_lbrouteextension_delete]