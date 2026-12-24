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

// [START dialogflow_v3beta1_sessionentitytypes_sessionentitytype_create]

import (
	"context"
	"fmt"
	"io"

	dialogflow "cloud.google.com/go/dialogflow/cx/apiv3beta1"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3beta1/cxpb"
	"google.golang.org/api/option"
)

// createSessionEntityType creates a session entity type for an active session.
func createSessionEntityType(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, sessionID string, entityTypeID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/agents/%s/sessions/%s", projectID, locationID, agentID, sessionID)
	sessionEntityType := &cxpb.SessionEntityType{
		Name:               fmt.Sprintf("%s/entityTypes/%s", parent, entityTypeID),
		EntityOverrideMode: cxpb.SessionEntityType_ENTITY_OVERRIDE_MODE_OVERRIDE,
		Entities: []*cxpb.EntityType_Entity{
			{
				Value:    "example-value",
				Synonyms: []string{"example-value", "example-synonym"},
			},
		},
	}

	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := dialogflow.NewSessionEntityTypesClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("NewSessionEntityTypesClient: %w", err)
	}
	defer client.Close()

	req := &cxpb.CreateSessionEntityTypeRequest{
		Parent:            parent,
		SessionEntityType: sessionEntityType,
	}

	resp, err := client.CreateSessionEntityType(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateSessionEntityType: %w", err)
	}

	fmt.Fprintf(w, "Created session entity type: %s\n", resp.GetName())
	return nil
}

// [END dialogflow_v3beta1_sessionentitytypes_sessionentitytype_create]