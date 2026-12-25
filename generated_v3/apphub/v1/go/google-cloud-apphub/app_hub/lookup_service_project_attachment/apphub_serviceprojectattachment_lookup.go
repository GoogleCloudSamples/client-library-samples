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

// [START apphub_v1_apphub_lookup_service_project_attachment]

import (
	"context"
	"fmt"
	"io"

	apphub "cloud.google.com/go/apphub/apiv1"
	apphubpb "cloud.google.com/go/apphub/apiv1/apphubpb"
)

// lookupServiceProjectAttachment retrieves the service project attachment for a given project and location.
func lookupServiceProjectAttachment(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	client, err := apphub.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	req := &apphubpb.LookupServiceProjectAttachmentRequest{
		Name: name,
	}

	resp, err := client.LookupServiceProjectAttachment(ctx, req)
	if err != nil {
		return fmt.Errorf("looking up service project attachment in project %q, location %q: %w", projectID, locationID, err)
	}

	fmt.Fprintf(w, "Retrieved service project attachment: %s\n", resp.GetServiceProjectAttachment().GetName())

	return nil
}

// [END apphub_v1_apphub_lookup_service_project_attachment]