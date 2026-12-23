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

// [START discoveryengine_v1alpha_sessionservice_session_create]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1alpha"
	discoveryenginepb "cloud.google.com/go/discoveryengine/apiv1alpha/discoveryenginepb"
)

// createSession creates a new session in the specified data store.
func createSession(ctx context.Context, w io.Writer, projectID string, locationID string, collectionID string, dataStoreID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/collections/%s/dataStores/%s", projectID, locationID, collectionID, dataStoreID)
	session := &discoveryenginepb.Session{
		State:        discoveryenginepb.Session_IN_PROGRESS,
		UserPseudoId: "example-user-pseudo-id",
	}

	client, err := discoveryengine.NewSessionClient(ctx)
	if err != nil {
		return fmt.Errorf("creating session client: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.CreateSessionRequest{
		Parent:  parent,
		Session: session,
	}

	resp, err := client.CreateSession(ctx, req)
	if err != nil {
		return fmt.Errorf("creating session in data store %q (collection %q, location %q, project %q): %w", dataStoreID, collectionID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Created session: %s\n", resp.GetName())
	return nil
}

// [END discoveryengine_v1alpha_sessionservice_session_create]