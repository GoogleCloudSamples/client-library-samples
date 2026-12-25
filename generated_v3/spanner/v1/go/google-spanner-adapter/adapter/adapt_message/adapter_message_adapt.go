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

// [START spanner_v1_adapter_adapt_message]

import (
	"context"
	"fmt"
	"io"

	spanner "cloud.google.com/go/spanner/adapter/apiv1"
	adapterpb "cloud.google.com/go/spanner/adapter/apiv1/adapterpb"
)

// adaptMessage calls the Cloud Spanner Adapter AdaptMessage RPC.
func adaptMessage(ctx context.Context, w io.Writer, projectID string, instanceID string, databaseID string, sessionID string, protocol string) error {
	name := fmt.Sprintf("projects/%s/instances/%s/databases/%s/sessions/%s", projectID, instanceID, databaseID, sessionID)

	client, err := spanner.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	// CQL v4 OPTIONS frame (version=0x04, flags=0x00, stream=0x0000, opcode=0x05, length=0)
	payload := []byte{0x04, 0x00, 0x00, 0x00, 0x05, 0x00, 0x00, 0x00, 0x00}

	req := &adapterpb.AdaptMessageRequest{
		Name:     name,
		Protocol: protocol,
		Payload:  payload,
	}

	stream, err := client.AdaptMessage(ctx, req)
	if err != nil {
		return fmt.Errorf("AdaptMessage failed: %w", err)
	}

	for {
		resp, err := stream.Recv()
		if err == io.EOF {
			break
		}
		if err != nil {
			return fmt.Errorf("Recv failed: %w", err)
		}
		fmt.Fprintf(w, "Received response payload with %d bytes\n", len(resp.GetPayload()))
	}

	return nil
}

// [END spanner_v1_adapter_adapt_message]
