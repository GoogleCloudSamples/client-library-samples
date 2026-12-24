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

// [START dialogflow_v3_sessionentitytypes_sessionentitytype_update]

import (
	"context"
	"fmt"
	"io"

	cx "cloud.google.com/go/dialogflow/cx/apiv3"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3/cxpb"
	"google.golang.org/api/option"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateSessionEntityType updates an existing session entity type's override mode in a Dialogflow CX session.
func updateSessionEntityType(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, sessionID string, entityTypeID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/agents/%s/sessions/%s/entityTypes/%s",
		projectID, locationID, agentID, sessionID, entityTypeID)

	sessionEntityType := &cxpb.SessionEntityType{
		Name:               name,
		EntityOverrideMode: cxpb.SessionEntityType_ENTITY_OVERRIDE_MODE_SUPPLEMENT,
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"entity_override_mode"},
	}

	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := cx.NewSessionEntityTypesClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating SessionEntityTypesClient: %w", err)
	}
	defer client.Close()

	req := &cxpb.UpdateSessionEntityTypeRequest{
		SessionEntityType: sessionEntityType,
		UpdateMask:        updateMask,
	}

	response, err := client.UpdateSessionEntityType(ctx, req)
	if err != nil {
		return fmt.Errorf("updating session entity type %q in session %q in agent %q in project %q (location %q): %w", entityTypeID, sessionID, agentID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Updated session entity type: %s\n", response.GetName())

	return nil
}

// [END dialogflow_v3_sessionentitytypes_sessionentitytype_update]