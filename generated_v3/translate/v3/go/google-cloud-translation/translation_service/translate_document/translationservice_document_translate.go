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

// [START translate_v3_translationservice_translate_document]

import (
	"context"
	"fmt"
	"io"

	translate "cloud.google.com/go/translate/apiv3"
	"cloud.google.com/go/translate/apiv3/translatepb"
)

// translateDocument translates a document into the target language.
func translateDocument(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	targetLanguageCode := "fr"

	// Construct a minimal valid PDF containing text to translate.
	header := "%PDF-1.4\n"
	obj1 := "1 0 obj\n<< /Type /Catalog /Pages 2 0 R >>\nendobj\n"
	obj2 := "2 0 obj\n<< /Type /Pages /Kids [3 0 R] /Count 1 >>\nendobj\n"
	obj3 := "3 0 obj\n<< /Type /Page /Parent 2 0 R /MediaBox [0 0 612 792] /Contents 4 0 R /Resources << /Font << /F1 5 0 R >> >> >>\nendobj\n"
	streamContent := "BT\n/F1 24 Tf\n100 700 Td\n(Hello, world!) Tj\nET\n"
	obj4 := fmt.Sprintf("4 0 obj\n<< /Length %d >>\nstream\n%sendstream\nendobj\n", len(streamContent), streamContent)
	obj5 := "5 0 obj\n<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica >>\nendobj\n"

	offset1 := len(header)
	offset2 := offset1 + len(obj1)
	offset3 := offset2 + len(obj2)
	offset4 := offset3 + len(obj3)
	offset5 := offset4 + len(obj4)
	xrefOffset := offset5 + len(obj5)

	xref := fmt.Sprintf("xref\n0 6\n0000000000 65535 f \n%010d 00000 n \n%010d 00000 n \n%010d 00000 n \n%010d 00000 n \n%010d 00000 n \n",
		offset1, offset2, offset3, offset4, offset5)
	trailer := fmt.Sprintf("trailer\n<< /Size 6 /Root 1 0 R >>\nstartxref\n%d\n%%%%EOF\n", xrefOffset)
	pdfBytes := []byte(header + obj1 + obj2 + obj3 + obj4 + obj5 + xref + trailer)

	documentInputConfig := &translatepb.DocumentInputConfig{
		Source: &translatepb.DocumentInputConfig_Content{
			Content: pdfBytes,
		},
		MimeType: "application/pdf",
	}

	client, err := translate.NewTranslationClient(ctx)
	if err != nil {
		return fmt.Errorf("NewTranslationClient failed: %w", err)
	}
	defer client.Close()

	req := &translatepb.TranslateDocumentRequest{
		Parent:              parent,
		TargetLanguageCode:  targetLanguageCode,
		DocumentInputConfig: documentInputConfig,
	}

	resp, err := client.TranslateDocument(ctx, req)
	if err != nil {
		return fmt.Errorf("TranslateDocument failed: %w", err)
	}

	docTranslation := resp.GetDocumentTranslation()
	for _, output := range docTranslation.GetByteStreamOutputs() {
		fmt.Fprintf(w, "Translated document content: %s\n", string(output))
	}
	if lang := docTranslation.GetDetectedLanguageCode(); lang != "" {
		fmt.Fprintf(w, "Detected source language: %s\n", lang)
	}

	return nil
}

// [END translate_v3_translationservice_translate_document]