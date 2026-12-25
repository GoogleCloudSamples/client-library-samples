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

// [START dataplex_v1_businessglossaryservice_glossaryterm_get]

import (
	"context"
	"fmt"
	"io"

	dataplex "cloud.google.com/go/dataplex/apiv1"
	dataplexpb "cloud.google.com/go/dataplex/apiv1/dataplexpb"
)

// Use the GetGlossaryTerm method.
func getGlossaryTerm(ctx context.Context, w io.Writer, locationID string, glossaryID string, termID string, projectID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/glossaries/%s/terms/%s", projectID, locationID, glossaryID, termID)

	client, err := dataplex.NewBusinessGlossaryRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewBusinessGlossaryRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &dataplexpb.GetGlossaryTermRequest{
		Name: name,
	}

	resp, err := client.GetGlossaryTerm(ctx, req)
	if err != nil {
		return fmt.Errorf("GetGlossaryTerm failed: %w", err)
	}

	fmt.Fprintf(w, "Successfully retrieved glossary term: %s\n", resp.GetName())
	return nil
}

// [END dataplex_v1_businessglossaryservice_glossaryterm_get]
