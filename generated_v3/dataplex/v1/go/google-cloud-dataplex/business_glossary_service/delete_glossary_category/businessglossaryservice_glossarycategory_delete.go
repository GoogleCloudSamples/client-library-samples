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

// [START dataplex_v1_businessglossaryservice_glossarycategory_delete]

import (
	"context"
	"fmt"
	"io"

	dataplex "cloud.google.com/go/dataplex/apiv1"
	"cloud.google.com/go/dataplex/apiv1/dataplexpb"
)

// deleteGlossaryCategory deletes a category from a glossary.
func deleteGlossaryCategory(ctx context.Context, w io.Writer, locationID string, glossaryID string, categoryID string, projectID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/glossaries/%s/categories/%s", projectID, locationID, glossaryID, categoryID)

	client, err := dataplex.NewBusinessGlossaryRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewBusinessGlossaryRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &dataplexpb.DeleteGlossaryCategoryRequest{
		Name: name,
	}

	if err := client.DeleteGlossaryCategory(ctx, req); err != nil {
		return fmt.Errorf("DeleteGlossaryCategory: %w", err)
	}

	fmt.Fprintf(w, "Deleted glossary category: %s\n", name)
	return nil
}

// [END dataplex_v1_businessglossaryservice_glossarycategory_delete]
