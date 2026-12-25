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

// [START firestore_v1_firestore_partition_query]

import (
	"context"
	"fmt"
	"io"

	firestore "cloud.google.com/go/firestore/apiv1"
	"cloud.google.com/go/firestore/apiv1/firestorepb"
	"google.golang.org/api/iterator"
)

// partitionQuery splits a query into multiple partition cursors for parallel processing.
func partitionQuery(ctx context.Context, w io.Writer, projectID string, databaseID string) error {
	parent := fmt.Sprintf("projects/%s/databases/%s/documents", projectID, databaseID)
	structuredQuery := &firestorepb.StructuredQuery{
		From: []*firestorepb.StructuredQuery_CollectionSelector{
			{
				CollectionId:   "example-collection",
				AllDescendants: true,
			},
		},
		OrderBy: []*firestorepb.StructuredQuery_Order{
			{
				Field: &firestorepb.StructuredQuery_FieldReference{
					FieldPath: "__name__",
				},
				Direction: firestorepb.StructuredQuery_ASCENDING,
			},
		},
	}
	partitionCount := int64(2)

	client, err := firestore.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("firestore.NewClient: %w", err)
	}
	defer client.Close()

	req := &firestorepb.PartitionQueryRequest{
		Parent: parent,
		QueryType: &firestorepb.PartitionQueryRequest_StructuredQuery{
			StructuredQuery: structuredQuery,
		},
		PartitionCount: partitionCount,
	}

	it := client.PartitionQuery(ctx, req)
	count := 0
	for {
		cursor, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("PartitionQuery iteration failed: %w", err)
		}
		count++
		fmt.Fprintf(w, "Partition cursor: %v\n", cursor)
	}
	fmt.Fprintf(w, "Partition query completed: %d partition(s) returned\n", count)

	return nil
}

// [END firestore_v1_firestore_partition_query]