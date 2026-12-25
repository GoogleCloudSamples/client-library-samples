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

// [START contactcenterinsights_v1_contactcenterinsights_view_update]

import (
	"context"
	"fmt"
	"io"

	contactcenterinsights "cloud.google.com/go/contactcenterinsights/apiv1"
	"cloud.google.com/go/contactcenterinsights/apiv1/contactcenterinsightspb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateView updates an existing view in Contact Center Insights.
func updateView(ctx context.Context, w io.Writer, projectID string, locationID string, viewID string) error {
	view := &contactcenterinsightspb.View{
		Name:        fmt.Sprintf("projects/%s/locations/%s/views/%s", projectID, locationID, viewID),
		DisplayName: "updated_view",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"display_name"},
	}

	client, err := contactcenterinsights.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	req := &contactcenterinsightspb.UpdateViewRequest{
		View:       view,
		UpdateMask: updateMask,
	}

	updatedView, err := client.UpdateView(ctx, req)
	if err != nil {
		return fmt.Errorf("updating view %q in project %q and location %q: %w", viewID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Updated view: %s\n", updatedView.GetName())
	return nil
}

// [END contactcenterinsights_v1_contactcenterinsights_view_update]