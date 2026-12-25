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

// [START dialogflow_v3_sessionentitytypes_sessionentitytype_get]

import (
	"context"
	"fmt"
	"io"

	cx "cloud.google.com/go/dialogflow/cx/apiv3"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3/cxpb"
	"google.golang.org/api/option"
)

// getSessionEntityType retrieves an existing session entity type in Dialogflow CX.
func getSessionEntityType(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, sessionID string, entityTypeID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/agents/%s/sessions/%s/entityTypes/%s",
		projectID, locationID, agentID, sessionID, entityTypeID)

	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := cx.NewSessionEntityTypesClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating SessionEntityTypesClient: %w", err)
	}
	defer client.Close()

	req := &cxpb.GetSessionEntityTypeRequest{
		Name: name,
	}

	sessionEntityType, err := client.GetSessionEntityType(ctx, req)
	if err != nil {
		return fmt.Errorf("getting session entity type %q in project %q, location %q: %w", entityTypeID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Retrieved session entity type: %s\n", sessionEntityType.GetName())
	return nil
}

// [END dialogflow_v3_sessionentitytypes_sessionentitytype_get]