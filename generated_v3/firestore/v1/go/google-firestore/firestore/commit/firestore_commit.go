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

// [START firestore_v1_firestore_commit]

import (
	"context"
	"fmt"
	"io"

	firestore "cloud.google.com/go/firestore/apiv1"
	"cloud.google.com/go/firestore/apiv1/firestorepb"
)

// commit applies write operations atomically to the Firestore database.
func commit(ctx context.Context, w io.Writer, projectID string, databaseID string) error {
	database := fmt.Sprintf("projects/%s/databases/%s", projectID, databaseID)

	docName := fmt.Sprintf("%s/documents/example-collection/example-document", database)
	doc := &firestorepb.Document{
		Name: docName,
		Fields: map[string]*firestorepb.Value{
			"message": {
				ValueType: &firestorepb.Value_StringValue{
					StringValue: "Hello, World!",
				},
			},
		},
	}
	writes := []*firestorepb.Write{
		{
			Operation: &firestorepb.Write_Update{
				Update: doc,
			},
		},
	}

	client, err := firestore.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("firestore.NewClient: %w", err)
	}
	defer client.Close()

	req := &firestorepb.CommitRequest{
		Database: database,
		Writes:   writes,
	}

	resp, err := client.Commit(ctx, req)
	if err != nil {
		return fmt.Errorf("Commit: %w", err)
	}

	fmt.Fprintf(w, "Committed writes successfully: %d result(s)\n", len(resp.GetWriteResults()))

	return nil
}

// [END firestore_v1_firestore_commit]