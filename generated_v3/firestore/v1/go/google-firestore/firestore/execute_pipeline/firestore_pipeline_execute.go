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

// [START firestore_v1_firestore_execute_pipeline]

import (
	"context"
	"fmt"
	"io"

	firestore "cloud.google.com/go/firestore/apiv1"
	firestorepb "cloud.google.com/go/firestore/apiv1/firestorepb"
)

// executePipeline executes a structured pipeline query against a Firestore database.
func executePipeline(ctx context.Context, w io.Writer, projectID string, databaseID string) error {
	database := fmt.Sprintf("projects/%s/databases/%s", projectID, databaseID)

	pipeline := &firestorepb.Pipeline{
		Stages: []*firestorepb.Pipeline_Stage{
			{
				Name: "collection",
				Args: []*firestorepb.Value{
					{
						ValueType: &firestorepb.Value_ReferenceValue{
							ReferenceValue: "/items",
						},
					},
				},
			},
			{
				Name: "limit",
				Args: []*firestorepb.Value{
					{
						ValueType: &firestorepb.Value_IntegerValue{
							IntegerValue: 5,
						},
					},
				},
			},
		},
	}
	structuredPipeline := &firestorepb.StructuredPipeline{
		Pipeline: pipeline,
	}

	client, err := firestore.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("firestore.NewClient: %w", err)
	}
	defer client.Close()

	req := &firestorepb.ExecutePipelineRequest{
		Database: database,
		PipelineType: &firestorepb.ExecutePipelineRequest_StructuredPipeline{
			StructuredPipeline: structuredPipeline,
		},
	}

	stream, err := client.ExecutePipeline(ctx, req)
	if err != nil {
		return fmt.Errorf("client.ExecutePipeline: %w", err)
	}

	for {
		resp, err := stream.Recv()
		if err == io.EOF {
			break
		}
		if err != nil {
			return fmt.Errorf("stream.Recv: %w", err)
		}
		fmt.Fprintf(w, "Received response: %v\n", resp)
	}

	return nil
}

// [END firestore_v1_firestore_execute_pipeline]