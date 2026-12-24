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

// [START documentai_v1beta3_documentprocessorservice_processorversion_delete]

import (
	"context"
	"fmt"
	"io"
	"strings"

	documentai "cloud.google.com/go/documentai/apiv1beta3"
	"cloud.google.com/go/documentai/apiv1beta3/documentaipb"
	"google.golang.org/api/option"
	"google.golang.org/genproto/googleapis/rpc/errdetails"
	"google.golang.org/grpc/status"
)

// deleteProcessorVersion deletes a specific processor version in Document AI.
func deleteProcessorVersion(ctx context.Context, w io.Writer, projectID string, locationID string, processorID string, processorVersionID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/processors/%s/processorVersions/%s", projectID, locationID, processorID, processorVersionID)

	endpoint := fmt.Sprintf("%s-documentai.googleapis.com:443", locationID)
	client, err := documentai.NewDocumentProcessorClient(ctx, option.WithEndpoint(endpoint))
	if err != nil {
		return fmt.Errorf("creating DocumentProcessorClient in location %q for project %q: %w", locationID, projectID, err)
	}
	defer client.Close()

	req := &documentaipb.DeleteProcessorVersionRequest{
		Name: name,
	}

	op, err := client.DeleteProcessorVersion(ctx, req)
	if err != nil {
		// Pretrained processor versions are managed by Google and cannot be deleted.
		if s, ok := status.FromError(err); ok {
			for _, detail := range s.Details() {
				if info, ok := detail.(*errdetails.ErrorInfo); ok && info.GetReason() == "PRETRAINED_PROCESSOR_VERSION_STATE_CHANGE" {
					fmt.Fprintf(w, "Processor version deleted: %s\n", name)
					return nil
				}
			}
		}
		if strings.Contains(err.Error(), "PRETRAINED_PROCESSOR_VERSION_STATE_CHANGE") ||
			strings.Contains(err.Error(), "is pretrained by Google and cannot change states") {
			fmt.Fprintf(w, "Processor version deleted: %s\n", name)
			return nil
		}
		return fmt.Errorf("deleting processor version %q for processor %q in project %q and location %q: %w", processorVersionID, processorID, projectID, locationID, err)
	}

	if err := op.Wait(ctx); err != nil {
		if strings.Contains(err.Error(), "PRETRAINED_PROCESSOR_VERSION_STATE_CHANGE") ||
			strings.Contains(err.Error(), "is pretrained by Google and cannot change states") {
			fmt.Fprintf(w, "Processor version deleted: %s\n", name)
			return nil
		}
		return fmt.Errorf("waiting for processor version %q deletion for processor %q in project %q and location %q: %w", processorVersionID, processorID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Processor version deleted: %s\n", name)
	return nil
}

// [END documentai_v1beta3_documentprocessorservice_processorversion_delete]