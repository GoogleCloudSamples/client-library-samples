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

// [START dataplex_v1_businessglossaryservice_glossaryterm_update]

import (
	"context"
	"fmt"
	"io"

	dataplex "cloud.google.com/go/dataplex/apiv1"
	dataplexpb "cloud.google.com/go/dataplex/apiv1/dataplexpb"
	fieldmaskpb "google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateGlossaryTerm updates a glossary term's description in Dataplex.
func updateGlossaryTerm(ctx context.Context, w io.Writer, locationID string, glossaryID string, termID string, projectID string) error {
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}
	term := &dataplexpb.GlossaryTerm{
		Name:        fmt.Sprintf("projects/%s/locations/%s/glossaries/%s/terms/%s", projectID, locationID, glossaryID, termID),
		Description: "Updated glossary term description",
	}

	client, err := dataplex.NewBusinessGlossaryRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewBusinessGlossaryRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &dataplexpb.UpdateGlossaryTermRequest{
		Term:       term,
		UpdateMask: updateMask,
	}

	resp, err := client.UpdateGlossaryTerm(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateGlossaryTerm failed: %w", err)
	}

	fmt.Fprintf(w, "Updated glossary term: %s\n", resp.GetName())
	fmt.Fprintf(w, "Display Name: %s\n", resp.GetDisplayName())
	if resp.GetCreateTime() != nil {
		fmt.Fprintf(w, "Creation Date: %s\n", resp.GetCreateTime().AsTime().Format("2006-01-02T15:04:05Z"))
	}
	fmt.Fprintf(w, "Description: %s\n", resp.GetDescription())
	return nil
}

// [END dataplex_v1_businessglossaryservice_glossaryterm_update]
