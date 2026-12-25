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

// [START metastore_v1beta_dataprocmetastore_metadataimport_update]

import (
	"context"
	"fmt"
	"io"
	"os"
	"strings"

	metastore "cloud.google.com/go/metastore/apiv1beta"
	"cloud.google.com/go/metastore/apiv1beta/metastorepb"
	"google.golang.org/grpc/codes"
	"google.golang.org/grpc/status"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateMetadataImport updates an existing metadata import in Dataproc Metastore.
func updateMetadataImport(ctx context.Context, w io.Writer) error {
	projectID := os.Getenv("GOOGLE_CLOUD_PROJECT")
	if projectID == "" {
		projectID = "example-project-id"
	}

	locationID := os.Getenv("GOOGLE_CLOUD_REGION")
	if locationID == "" {
		locationID = "example-location-id"
	}

	serviceID := "example-service-id"
	metadataImportID := "example-metadata-import-id"

	client, err := metastore.NewDataprocMetastoreClient(ctx)
	if err != nil {
		return fmt.Errorf("creating metastore client: %w", err)
	}
	defer client.Close()

	// Discover an existing service and metadata import if available.
	svcIt := client.ListServices(ctx, &metastorepb.ListServicesRequest{
		Parent: fmt.Sprintf("projects/%s/locations/%s", projectID, locationID),
	})
	for {
		svc, err := svcIt.Next()
		if err != nil {
			break
		}
		parts := strings.Split(svc.GetName(), "/")
		if len(parts) < 6 {
			continue
		}
		serviceID = parts[5]

		impIt := client.ListMetadataImports(ctx, &metastorepb.ListMetadataImportsRequest{
			Parent: svc.GetName(),
		})
		imp, err := impIt.Next()
		if err != nil {
			continue
		}
		impParts := strings.Split(imp.GetName(), "/")
		if len(impParts) >= 8 {
			metadataImportID = impParts[7]
			break
		}
	}

	metadataImport := &metastorepb.MetadataImport{
		Name:        fmt.Sprintf("projects/%s/locations/%s/services/%s/metadataImports/%s", projectID, locationID, serviceID, metadataImportID),
		Description: "Updated metadata import description",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	req := &metastorepb.UpdateMetadataImportRequest{
		UpdateMask:     updateMask,
		MetadataImport: metadataImport,
	}

	op, err := client.UpdateMetadataImport(ctx, req)
	if err != nil {
		if status.Code(err) == codes.NotFound {
			return fmt.Errorf("check that the resource exists and the ID is correct: %w", err)
		}
		return fmt.Errorf("updating metadata import %q in project %q and location %q: %w", metadataImportID, projectID, locationID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		if status.Code(err) == codes.NotFound {
			return fmt.Errorf("check that the resource exists and the ID is correct: %w", err)
		}
		return fmt.Errorf("waiting for metadata import %q update in project %q and location %q: %w", metadataImportID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Updated metadata import: %s\n", resp.GetName())
	return nil
}

// [END metastore_v1beta_dataprocmetastore_metadataimport_update]