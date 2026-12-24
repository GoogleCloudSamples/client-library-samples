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

// [START firestore_v1_firestore_en_list]

import (
	"context"
	"fmt"
	"io"

	firestore "cloud.google.com/go/firestore/apiv1"
	"cloud.google.com/go/firestore/apiv1/firestorepb"
	"google.golang.org/grpc/metadata"
)

// Use the Listen method.
func listen(ctx context.Context, w io.Writer, projectID string, databaseID string) error {
	database := fmt.Sprintf("projects/%s/databases/%s", projectID, databaseID)

	client, err := firestore.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	ctx = metadata.AppendToOutgoingContext(ctx, "x-goog-request-params", fmt.Sprintf("database=%s", database))
	stream, err := client.Listen(ctx)
	if err != nil {
		return fmt.Errorf("Listen failed: %w", err)
	}
	defer stream.CloseSend()

	docTarget := &firestorepb.Target_DocumentsTarget{
		Documents: []string{
			fmt.Sprintf("%s/documents/example-collection/example-document", database),
		},
	}
	target := &firestorepb.Target{
		TargetType: &firestorepb.Target_Documents{
			Documents: docTarget,
		},
		TargetId: 1,
	}
	req := &firestorepb.ListenRequest{
		Database: database,
		TargetChange: &firestorepb.ListenRequest_AddTarget{
			AddTarget: target,
		},
	}

	if err := stream.Send(req); err != nil {
		return fmt.Errorf("Send failed: %w", err)
	}

	resp, err := stream.Recv()
	if err != nil {
		return fmt.Errorf("Recv failed: %w", err)
	}

	fmt.Fprintf(w, "Received response: %v\n", resp)
	return nil
}

// [END firestore_v1_firestore_en_list]