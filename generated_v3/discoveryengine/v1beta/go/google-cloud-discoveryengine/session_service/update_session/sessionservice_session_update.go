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

// [START discoveryengine_v1beta_sessionservice_session_update]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1beta"
	discoveryenginepb "cloud.google.com/go/discoveryengine/apiv1beta/discoveryenginepb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateSession updates the display name of an existing session in Google Cloud Discovery Engine.
func updateSession(ctx context.Context, w io.Writer, projectID string, locationID string, dataStoreID string, sessionID string) error {
	session := &discoveryenginepb.Session{
		Name:        fmt.Sprintf("projects/%s/locations/%s/dataStores/%s/sessions/%s", projectID, locationID, dataStoreID, sessionID),
		DisplayName: "updated-session-display-name",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"display_name"},
	}

	client, err := discoveryengine.NewSessionClient(ctx)
	if err != nil {
		return fmt.Errorf("creating session client: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.UpdateSessionRequest{
		Session:    session,
		UpdateMask: updateMask,
	}

	resp, err := client.UpdateSession(ctx, req)
	if err != nil {
		return fmt.Errorf("updating session %q in project %q location %q data store %q: %w", sessionID, projectID, locationID, dataStoreID, err)
	}

	fmt.Fprintf(w, "Updated session: %s\n", resp.GetName())
	return nil
}

// [END discoveryengine_v1beta_sessionservice_session_update]